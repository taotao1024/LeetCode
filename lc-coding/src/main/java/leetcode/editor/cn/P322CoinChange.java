package leetcode.editor.cn;

// 零钱兑换
//给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount，表示总金额。 
//
// 计算并返回可以凑成总金额所需的 最少 的硬币个数。如果没有任何一种硬币组合能组成总金额，返回 -1 。 
//
// 你可以认为每种硬币的数量是无限的。 
//
// 
//
// 示例 1： 
//
// 
//输入：coins = [1, 2, 5], amount = 11
//输出：3 
//解释：11 = 5 + 5 + 1 
//
// 示例 2： 
//
// 
//输入：coins = [2], amount = 3
//输出：-1 
//
// 示例 3： 
//
// 
//输入：coins = [1], amount = 0
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 1 <= coins.length <= 12 
// 1 <= coins[i] <= 2³¹ - 1 
// 0 <= amount <= 10⁴ 
// 
//
// Related Topics 广度优先搜索 数组 动态规划 背包问题 完全背包 👍 3324 👎 0


import java.util.Arrays;

public class P322CoinChange {

    public static void main(String[] args) {
        Solution solution = new P322CoinChange().new Solution();

        check(solution, new int[]{1, 2, 5}, 11, 3);
        check(solution, new int[]{2}, 3, -1);
        check(solution, new int[]{1}, 0, 0);
        check(solution, new int[]{1}, 2, 2);
        check(solution, new int[]{2}, 4, 2);
        check(solution, new int[]{2, 4}, 7, -1);
        check(solution, new int[]{1, 3, 4}, 6, 2);
        check(solution, new int[]{5, 1}, 6, 2);
        check(solution, new int[]{3, 1}, 4, 2);
        check(solution, new int[]{7}, 14, 2);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] coins, int amount, int expected) {
        int actual = solution.coinChange(coins, amount);
        if (actual != expected) {
            throw new AssertionError("coins=" + Arrays.toString(coins)
                    + ", amount=" + amount
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 动态规划
         * 时间复杂度：O(m log m + n * m)
         * 空间复杂度：O(n)
         *
         * @param coins
         * @param amount
         * @return
         */
        public int coinChange(int[] coins, int amount) {
            // coins 题目未保证有序，排序后下面的 break 才安全
            Arrays.sort(coins);

            // sum[i] 表示组成金额 i 所需的最少硬币个数
            int[] sum = new int[amount + 1];
            Arrays.fill(sum, Integer.MAX_VALUE);
            sum[0] = 0;

            // 枚举每个金额 i，再枚举可以使用的硬币
            for (int i = 1; i <= amount; i++) {
                for (int coin : coins) {
                    if (coin > i) {
                        break;
                    }

                    // sum[i - coin] 不可达时不能加 1，否则 Integer.MAX_VALUE 会溢出
                    if (sum[i - coin] == Integer.MAX_VALUE) {
                        continue;
                    }

                    sum[i] = Math.min(sum[i], sum[i - coin] + 1);
                }
            }

            return sum[amount] == Integer.MAX_VALUE ? -1 : sum[amount];
        }

        /**
         * 动态规划
         * 时间复杂度：O(n * m)
         * 空间复杂度：O(n)
         *
         * @param coins
         * @param amount
         * @return
         */
        public int coinChange1(int[] coins, int amount) {
            int max = amount + 1;
            int[] dp = new int[amount + 1];
            Arrays.fill(dp, max);
            dp[0] = 0;
            for (int i = 1; i <= amount; i++) {
                for (int j = 0; j < coins.length; j++) {
                    if (coins[j] <= i) {
                        dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
                    }
                }
            }
            return dp[amount] > amount ? -1 : dp[amount];
        }

        /**
         * 递归+备忘录
         * 时间复杂度：O(n * m)
         * 空间复杂度：O(n)
         *
         * @param coins
         * @param amount
         * @return
         */
        public int coinChange3(int[] coins, int amount) {

            return -1;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}