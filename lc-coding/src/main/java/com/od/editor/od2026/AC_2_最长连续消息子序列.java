package com.od.editor.od2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 最长连续消息子序列。
 *
 * <p>问题：给定消息编号序列 seqs 和阈值 threshold。需要在原序列中选择一个子序列，
 * 要求子序列的数值连续，即 k, k+1, k+2, ...，且这些数字在原序列中的索引位置依次递增。
 * 若最长连续消息子序列长度达到 threshold，则网络状况为 1，否则为 0。</p>
 *
 * <p>算法：按末值动态规划。dp[x] 表示此前已经扫描过的消息中，以编号 x 结尾的
 * 最长连续消息子序列长度。处理当前编号 x 时，只能接在 x-1 后面，
 * 因此当前长度为 dp[x-1] + 1。重复编号不能用当前编号延长自身，
 * 所以用旧状态计算后再更新 dp[x]，并保留较大长度。</p>
 *
 * <p>全局维护最长长度 bestLen 和对应末值 bestEnd。长度相同时选择末值更大的方案，
 * 因为序列数值逐个加一，只需长度和末值即可还原完整子序列。</p>
 *
 * <p>复杂度：时间复杂度 O(n)，空间复杂度 O(m)，其中 m 为不同消息编号数量。</p>
 */
public class AC_2_最长连续消息子序列 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, new int[]{1, 2, 3, 2, 4, 5}, 3,
                1, new int[]{1, 2, 3, 4, 5});

        check(solution, new int[]{3, 4, 5, 1, 2, 3}, 3,
                1, new int[]{3, 4, 5});

        check(solution, new int[]{5, 1, 3, 8}, 3,
                0, new int[]{8});

        check(solution, new int[]{1, 1, 1, 2}, 2,
                1, new int[]{1, 2});

        check(solution, new int[]{10, 11, 12, 1}, 3,
                1, new int[]{10, 11, 12});

        check(solution, new int[]{1000000000, 1000000001, 1000000002}, 3,
                1, new int[]{1000000000, 1000000001, 1000000002});

        check(solution, new int[0], 1,
                0, new int[0]);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] seqs, int threshold,
                              int expectedStatus, int[] expectedSequence) {
        Result actual = solution.longestConsecutiveMessages(seqs, threshold);
        if (actual.status != expectedStatus || !equals(actual.sequence, expectedSequence)) {
            throw new AssertionError("seqs=" + Arrays.toString(seqs)
                    + ", threshold=" + threshold
                    + ", expectedStatus=" + expectedStatus
                    + ", expectedSequence=" + Arrays.toString(expectedSequence)
                    + ", actualStatus=" + actual.status
                    + ", actualSequence=" + actual.sequence);
        }
    }

    private static boolean equals(List<Integer> list, int[] array) {
        if (list.size() != array.length) {
            return false;
        }

        for (int i = 0; i < array.length; i++) {
            if (!list.get(i).equals(array[i])) {
                return false;
            }
        }

        return true;
    }

    public static class Result {
        private final int status;
        private final List<Integer> sequence;

        public Result(int status, List<Integer> sequence) {
            this.status = status;
            this.sequence = sequence;
        }
    }

    static class Solution {
        /**
         * 返回网络状态和最长连续消息子序列。
         *
         * @param seqs      消息编号序列
         * @param threshold 网络良好所需的子序列长度阈值
         * @return status 为 1 表示良好，0 表示较差；sequence 为最长连续消息子序列
         */
        public Result longestConsecutiveMessages(int[] seqs, int threshold) {
            if (seqs == null || seqs.length == 0) {
                return new Result(0, new ArrayList<>());
            }


            // key：消息编号，value：以该编号结尾的最长连续消息子序列长度
            Map<Integer, Integer> dp = new HashMap<>();
            int bestLen = 0;
            int bestEnd = 0;

            for (int x : seqs) {
                // 当前编号只能接在 x-1 后面，不能用当前编号自身扩展
                int curLen = dp.getOrDefault(x - 1, 0) + 1;

                // 重复编号保留已经得到的更长序列
                dp.put(x, Math.max(dp.getOrDefault(x, 0), curLen));

                // 长度更大时更新；长度相同时选择末值更大的方案
                if (curLen > bestLen || (curLen == bestLen && x > bestEnd)) {
                    bestLen = curLen;
                    bestEnd = x;
                }
            }

            List<Integer> sequence = new ArrayList<>();
            for (int value = bestEnd - bestLen + 1; value <= bestEnd; value++) {
                sequence.add(value);
            }

            int status = bestLen >= threshold ? 1 : 0;
            return new Result(status, sequence);
        }
    }
}
