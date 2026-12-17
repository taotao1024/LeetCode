package com.od.editor.od2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * 代码检视排班。
 *
 * <p>问题：给定若干 PR 的代码量和专家数量，按规则把 PR 分配给专家：
 * 每次把当前代码量最大的 PR 分给累计检视代码最少的专家；PR 代码量相同时编号小的优先；
 * 专家累计负载相同时编号小的优先。最后按专家编号从小到大输出，
 * 每位专家一行，行首是专家编号，随后是按编号从小到大排序的 PR 编号。
 * 没有分到 PR 的专家也必须输出。</p>
 *
 * <p>算法：排序 + 最小堆。先将 PR 按“代码量降序、编号升序”固定处理顺序；
 * 专家堆按“累计负载升序、专家编号升序”排序。依次取出堆顶专家分配当前 PR，
 * 更新其负载后再放回堆中。分配结束后，只对每位专家的 PR 编号排序并拼接专家编号。</p>
 *
 * <p>复杂度：设 PR 数 n，专家数 m。时间复杂度 O(n log n + n log m)；
 * 空间复杂度 O(n + m)（结果、PR 顺序数组、专家堆与分配列表）。</p>
 */
public class AC_1_代码检视排班 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 基础：大 PR 优先，负载最小的专家优先
        check(solution, new int[][]{{1, 5}, {2, 3}, {3, 3}, {4, 1}}, 2,
                Arrays.asList(
                        Arrays.asList(1, 1, 4),
                        Arrays.asList(2, 2, 3)));

        // PR 代码量相同，按 PR 编号升序处理
        check(solution, new int[][]{{3, 2}, {1, 2}, {2, 2}}, 3,
                Arrays.asList(
                        Arrays.asList(1, 1),
                        Arrays.asList(2, 2),
                        Arrays.asList(3, 3)));

        // 专家负载相同时，编号小的优先
        check(solution, new int[][]{{1, 4}, {2, 4}, {3, 4}, {4, 4}}, 2,
                Arrays.asList(
                        Arrays.asList(1, 1, 3),
                        Arrays.asList(2, 2, 4)));

        // 专家多于 PR：未分配到 PR 的专家也要输出
        check(solution, new int[][]{{1, 10}, {2, 5}}, 3,
                Arrays.asList(
                        Arrays.asList(1, 1),
                        Arrays.asList(2, 2),
                        Arrays.asList(3)));

        // 没有 PR
        check(solution, new int[0][], 2,
                Arrays.asList(
                        Arrays.asList(1),
                        Arrays.asList(2)));

        // PR 编号不连续
        check(solution, new int[][]{{9, 7}, {2, 7}, {5, 1}}, 2,
                Arrays.asList(
                        Arrays.asList(1, 2, 5),
                        Arrays.asList(2, 9)));

        // 只有一位专家：输出时 PR 编号仍需升序
        check(solution, new int[][]{{3, 10}, {1, 5}, {2, 7}}, 1,
                Arrays.asList(
                        Arrays.asList(1, 1, 2, 3)));

        // 负载并列时按专家编号打破平局
        check(solution, new int[][]{{1, 8}, {2, 6}, {3, 4}, {4, 2}, {5, 2}}, 3,
                Arrays.asList(
                        Arrays.asList(1, 1),
                        Arrays.asList(2, 2, 5),
                        Arrays.asList(3, 3, 4)));

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] prs, int expertCount,
                              List<List<Integer>> expected) {
        List<List<Integer>> actual = solution.assignReviews(prs, expertCount);
        List<List<Integer>> actual2 = solution.assignReviewsByScan(prs, expertCount);
        if (!expected.equals(actual) || !expected.equals(actual2)) {
            throw new AssertionError("prs=" + Arrays.deepToString(prs)
                    + ", expertCount=" + expertCount
                    + ", expected=" + expected
                    + ", assignReviews=" + actual
                    + ", assignReviewsByScan=" + actual2);
        }
    }

    static class Solution {
        /**
         * 排序 + 最小堆实现代码检视排班。
         *
         * @param prs          PR 数组，每个元素为 {prId, codeLines}
         * @param expertCount  专家数量，专家编号从 1 开始
         * @return 每行第一个元素为专家编号，后续为该专家分配到的 PR 编号（升序）
         */
        public List<List<Integer>> assignReviews(int[][] prs, int expertCount) {
            if (expertCount <= 0) {
                return new ArrayList<>();
            }
            if (prs == null || prs.length == 0) {
                return buildResult(expertCount);
            }

            int[][] order = copyPrs(prs);
            // 代码量降序；代码量相同则 PR 编号升序
            Arrays.sort(order, (a, b) -> {
                int cmp = Integer.compare(b[1], a[1]);
                if (cmp != 0) {
                    return cmp;
                }
                return Integer.compare(a[0], b[0]);
            });

            // 堆元素为 {累计负载, 专家编号}，负载相同则编号小的在堆顶
            PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> {
                int cmp = Long.compare(a[0], b[0]);
                if (cmp != 0) {
                    return cmp;
                }
                return Long.compare(a[1], b[1]);
            });
            for (int id = 1; id <= expertCount; id++) {
                heap.offer(new long[]{0L, id});
            }

            List<List<Integer>> assigned = initAssigned(expertCount);
            for (int[] pr : order) {
                long[] expert = heap.poll();
                int expertId = (int) expert[1];
                assigned.get(expertId - 1).add(pr[0]);
                // 累计负载使用 long，避免代码量累加后溢出
                heap.offer(new long[]{expert[0] + pr[1], expert[1]});
            }

            return buildResult(assigned, expertCount);
        }

        private List<List<Integer>> assigned;
        private long[] loads;

        /**
         * 线性扫描最小负载专家的实现，用于对照验证。
         *
         * @param prs          PR 数组，每个元素为 {prId, codeLines}
         * @param expertCount  专家数量
         * @return 与 assignReviews 相同的二维结果
         */
        public List<List<Integer>> assignReviewsByScan(int[][] prs, int expertCount) {
            if (expertCount <= 0) {
                return new ArrayList<>();
            }
            if (prs == null || prs.length == 0) {
                return buildResult(expertCount);
            }

            int[][] order = copyPrs(prs);
            Arrays.sort(order, (a, b) -> {
                int cmp = Integer.compare(b[1], a[1]);
                if (cmp != 0) {
                    return cmp;
                }
                return Integer.compare(a[0], b[0]);
            });

            assigned = initAssigned(expertCount);
            loads = new long[expertCount];
            for (int id = 1; id <= expertCount; id++) {
                loads[id - 1] = 0L;
            }

            for (int[] pr : order) {
                int best = 0;
                for (int i = 1; i < expertCount; i++) {
                    if (loads[i] < loads[best]
                            || (loads[i] == loads[best] && i < best)) {
                        best = i;
                    }
                }
                assigned.get(best).add(pr[0]);
                loads[best] += pr[1];
            }

            return buildResult(assigned, expertCount);
        }

        private int[][] copyPrs(int[][] prs) {
            int[][] copy = new int[prs.length][];
            for (int i = 0; i < prs.length; i++) {
                copy[i] = prs[i].clone();
            }
            return copy;
        }

        private List<List<Integer>> initAssigned(int expertCount) {
            List<List<Integer>> assigned = new ArrayList<>();
            for (int i = 0; i < expertCount; i++) {
                assigned.add(new ArrayList<>());
            }
            return assigned;
        }

        private List<List<Integer>> buildResult(int expertCount) {
            return buildResult(initAssigned(expertCount), expertCount);
        }

        private List<List<Integer>> buildResult(List<List<Integer>> assigned, int expertCount) {
            List<List<Integer>> result = new ArrayList<>();
            for (int id = 1; id <= expertCount; id++) {
                List<Integer> prIds = assigned.get(id - 1);
                Collections.sort(prIds);
                List<Integer> row = new ArrayList<>();
                row.add(id);
                row.addAll(prIds);
                result.add(row);
            }
            return result;
        }
    }
}
