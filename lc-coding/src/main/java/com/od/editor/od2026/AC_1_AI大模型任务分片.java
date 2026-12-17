package com.od.editor.od2026;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * AI大模型任务分片。
 *
 * <p>问题：给定连续算力任务数组 tasks 和阈值 limit。对区间 [l,r]（包含两端），
 * 只有当区间长度至少为 2 且区间和 sum(l,r) >= limit 时才允许分片。
 * 每次分片必须按 mid = floor((l+r)/2) 从正中间切一刀，产生左区间 [l,mid]
 * 和右区间 [mid+1,r]，并计 1 次成本；两个子区间继续独立按同样规则检查。
 * 求总分片成本。</p>
 *
 * <p>算法：前缀和 + 栈。先用前缀和把任意区间和变成 O(1) 相减；
 * 栈中保存待检查的闭区间。弹出后先判断长度和阈值，不满足就直接停止；
 * 满足则计数并按中点切分，只有父区间成功分片才把两个子区间入栈。
 * 因中点向下取整，奇数长度时左区间比右区间多一个任务，不能交换两侧。</p>
 *
 * <p>复杂度：设任务数 n。时间复杂度 O(n)，空间复杂度 O(n)（前缀和数组与栈）。</p>
 */
public class AC_1_AI大模型任务分片 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 偶数长度：一次分片后两个子区间长度都为 1
        check(solution, new int[]{1, 1}, 2, 1);
        // 奇数长度：左区间比右区间多一个任务
        check(solution, new int[]{1, 1, 1}, 2, 2);
        check(solution, new int[]{1, 1, 1, 1}, 2, 3);
        // 区间和小于阈值，不分片
        check(solution, new int[]{1, 1}, 3, 0);
        // 长度不足 2
        check(solution, new int[]{5}, 1, 0);
        check(solution, new int[0], 1, 0);
        // 父区间不满足时必须停止，不能越过它直接处理子区间
        check(solution, new int[]{100, -100, 100, -100}, 50, 0);
        // 含负数但父区间满足条件
        check(solution, new int[]{-100, 100, 100}, 50, 1);
        // 多层连续分片
        check(solution, new int[]{2, 2, 2, 2, 2}, 4, 4);
        // 阈值和区间和都为 0，仍然满足 >=
        check(solution, new int[]{0, 0, 0}, 0, 2);
        // 负数阈值
        check(solution, new int[]{-5, -5}, -10, 1);
        // 综合场景
        check(solution, new int[]{1, 2, 3, 4, 5, 6, 7}, 10, 4);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] tasks, int limit, int expected) {
        int actual = solution.splitCost(tasks, limit);
        int actual2 = solution.splitCost2(tasks, limit);
        if (actual != expected || actual2 != expected) {
            throw new AssertionError("tasks=" + Arrays.toString(tasks)
                    + ", limit=" + limit
                    + ", expected=" + expected
                    + ", splitCost=" + actual
                    + ", splitCost2=" + actual2);
        }
    }

    static class Solution {
        /**
         * 前缀和 + 栈的迭代实现，返回总分片成本。
         *
         * @param tasks 算力任务数组
         * @param limit 分片阈值
         * @return 总分片成本
         */
        public int splitCost(int[] tasks, int limit) {
            if (tasks == null || tasks.length < 2) {
                return 0;
            }

            int n = tasks.length;
            // prefix[i] 表示 tasks[0..i-1] 的和，区间 [l,r] 的和为 prefix[r+1] - prefix[l]
            long[] prefix = new long[n + 1];
            for (int i = 0; i < n; i++) {
                prefix[i + 1] = prefix[i] + tasks[i];
            }

            Deque<int[]> stack = new ArrayDeque<>();
            stack.push(new int[]{0, n - 1});
            int cost = 0;

            while (!stack.isEmpty()) {
                int[] range = stack.pop();
                int l = range[0];
                int r = range[1];

                // 长度不足 2，停止分片
                if (r - l + 1 < 2) {
                    continue;
                }
                // 区间和小于阈值，停止分片；负数场景同样适用
                long sum = prefix[r + 1] - prefix[l];
                if (sum < limit) {
                    continue;
                }

                // 满足条件则必须分片，计一次成本
                cost++;
                // 中点向下取整：奇数长度时左区间比右区间多一个任务
                int mid = (l + r) / 2;
                // 只有父区间成功分片，子区间才需要继续检查
                stack.push(new int[]{l, mid});
                stack.push(new int[]{mid + 1, r});
            }

            return cost;
        }

        private long[] prefix;
        private int splitLimit;

        /**
         * 前缀和 + 递归实现，返回总分片成本。
         *
         * @param tasks 算力任务数组
         * @param limit 分片阈值
         * @return 总分片成本
         */
        public int splitCost2(int[] tasks, int limit) {
            if (tasks == null || tasks.length < 2) {
                return 0;
            }

            int n = tasks.length;
            prefix = new long[n + 1];
            for (int i = 0; i < n; i++) {
                prefix[i + 1] = prefix[i] + tasks[i];
            }
            splitLimit = limit;
            return dfs(0, n - 1);
        }

        private int dfs(int l, int r) {
            if (r - l + 1 < 2) {
                return 0;
            }

            long sum = prefix[r + 1] - prefix[l];
            if (sum < splitLimit) {
                return 0;
            }

            int mid = (l + r) / 2;
            return 1 + dfs(l, mid) + dfs(mid + 1, r);
        }
    }
}
