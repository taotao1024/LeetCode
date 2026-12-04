package com.od.editor.od2026;

import java.util.Arrays;

/**
 * 瓷器展览布展方案。
 *
 * <p>问题：n 件瓷器按原始顺序摆放在一条直线上，每件瓷器有观赏价值 v[i] 和易碎等级 f[i]（1 到 3）。
 * 可以选择跳过部分瓷器，但至少展出一件，且展出顺序必须保持原始相对顺序。
 * 若相邻两件展出瓷器的易碎等级差的绝对值大于 1，则必须加装一块成本为 c 的缓冲隔板。
 * 求最大展览收益：展出瓷器价值和 - 隔板成本。</p>
 *
 * <p>算法：动态规划。定义 dp[k] 表示当前已处理的前缀中，最后一个展出瓷器易碎等级为 k + 1 时的最大非空收益。
 * 处理当前瓷器 (v, f) 时，可以单独展出它，也可以接在等级 1、2、3 的旧序列后；
 * 若旧等级与当前等级差大于 1，则扣除 c。所有转移完成后更新当前等级状态。
 * 保留旧状态等价于跳过当前瓷器。</p>
 *
 * <p>注意：等级 2 的瓷器即使价值为负，也可能作为等级 1 与等级 3 之间的桥梁来节省隔板成本，
 * 因此不能直接丢弃所有负价值瓷器。</p>
 *
 * <p>复杂度：时间复杂度 O(n)，空间复杂度 O(1)。收益可能超出 32 位整数，使用 long 计算。</p>
 */
public class AC_1_瓷器展览布展方案 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, new int[]{10, 20}, new int[]{1, 1}, 5, 30L);
        check(solution, new int[]{10, 5, 20}, new int[]{1, 2, 3}, 8, 35L);
        check(solution, new int[]{10, -1, 20}, new int[]{1, 2, 3}, 5, 29L);
        check(solution, new int[]{10, 1, 20}, new int[]{1, 3, 1}, 2, 30L);
        check(solution, new int[]{-5, -2, -3}, new int[]{1, 2, 3}, 10, -2L);
        check(solution, new int[]{-4}, new int[]{3}, 100, -4L);
        check(solution, new int[]{10, 20}, new int[]{1, 3}, 4, 26L);
        check(solution, new int[]{10, 20}, new int[]{1, 3}, 15, 20L);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] v, int[] f, int c, long expected) {
        long actual = solution.maxExhibitionProfit(v, f, c);
        if (actual != expected) {
            throw new AssertionError("v=" + Arrays.toString(v)
                    + ", f=" + Arrays.toString(f)
                    + ", c=" + c
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    static class Solution {
        /**
         * 计算最大展览收益。滑动数组实现
         *
         * <p>状态定义：dp[0]、dp[1]、dp[2] 分别表示当前已处理前缀中，
         * 最后一个展出瓷器的易碎等级为 1、2、3 时的最大非空收益。</p>
         *
         * @param v 观赏价值数组
         * @param f 易碎等级数组，取值为 1、2、3
         * @param c 每块缓冲隔板成本
         * @return 最大展览收益
         */
        public long maxExhibitionProfit(int[] v, int[] f, int c) {
            if (v == null || f == null || v.length == 0 || v.length != f.length) {
                return 0L;
            }

            // 用一个足够小的负数表示状态不可达，避免继续累加时发生 long 溢出
            final long NEG_INF = Long.MIN_VALUE / 4;

            // dp[0]、dp[1]、dp[2] 分别对应最后展出等级 1、2、3 的最大收益
            long[] dp = {NEG_INF, NEG_INF, NEG_INF};

            for (int i = 0; i < v.length; i++) {
                // 当前瓷器等级转成数组下标：等级 1、2、3 -> 下标 0、1、2
                int level = f[i] - 1;

                // 先复制旧状态，表示跳过当前瓷器时收益保持不变
                long[] next = dp.clone();

                // 单独展出当前瓷器，作为新序列的起点
                long best = v[i];

                // 尝试把当前瓷器接到任意旧序列后面
                for (int prev = 0; prev < 3; prev++) {
                    if (dp[prev] == NEG_INF) {
                        continue;
                    }

                    // 易碎等级差大于 1 时需要一块缓冲隔板
                    long fee = Math.abs(prev - level) > 1 ? c : 0L;

                    // 接上当前瓷器后的收益 = 旧收益 + 当前价值 - 隔板成本
                    best = Math.max(best, dp[prev] + v[i] - fee);
                }

                // 更新“以当前等级结尾”的最优状态
                next[level] = Math.max(next[level], best);

                // 当前瓷器处理完成，进入下一件瓷器
                dp = next;
            }

            // 最后一件展出瓷器的等级可能是 1、2、3，取三种状态的最大值
            return Math.max(dp[0], Math.max(dp[1], dp[2]));
        }


        /**
         * 递归版本实现
         *
         * @param v
         * @param f
         * @param c
         * @return
         */
        public long maxExhibitionProfit2(int[] v, int[] f, int c) {
            if (v == null || f == null || v.length == 0 || v.length != f.length) {
                return 0L;
            }

            final long NEG_INF = Long.MIN_VALUE / 4;
            long[][] memo = new long[v.length][4];

            for (long[] row : memo) {
                Arrays.fill(row, NEG_INF);
            }

            return dfs(0, 0, v, f, c, memo, NEG_INF);
        }

        private long dfs(int i, int prevLevel, int[] v, int[] f, int c,
                         long[][] memo, long NEG_INF) {
            if (i == v.length) {
                // 必须至少展出一件，因此空选择不可达
                return prevLevel == 0 ? NEG_INF : 0L;
            }

            if (memo[i][prevLevel] != NEG_INF) {
                return memo[i][prevLevel];
            }

            // 选择 1：跳过当前瓷器
            long skip = dfs(i + 1, prevLevel, v, f, c, memo, NEG_INF);

            // 选择 2：展出当前瓷器
            long fee = 0L;
            if (prevLevel != 0 && Math.abs(prevLevel - f[i]) > 1) {
                fee = c;
            }

            long take = (long) v[i] - fee
                    + dfs(i + 1, f[i], v, f, c, memo, NEG_INF);

            memo[i][prevLevel] = Math.max(skip, take);
            return memo[i][prevLevel];
        }
    }
}
