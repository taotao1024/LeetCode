package leetcode.editor.cn;

// 买卖股票的最佳时机
//给定一个数组 prices ，它的第 i 个元素 prices[i] 表示一支给定股票第 i 天的价格。 
//
// 你只能选择 某一天 买入这只股票，并选择在 未来的某一个不同的日子 卖出该股票。设计一个算法来计算你所能获取的最大利润。 
//
// 返回你可以从这笔交易中获取的最大利润。如果你不能获取任何利润，返回 0 。 
//
// 
//
// 示例 1： 
//
// 
//输入：[7,1,5,3,6,4]
//输出：5
//解释：在第 2 天（股票价格 = 1）的时候买入，在第 5 天（股票价格 = 6）的时候卖出，最大利润 = 6-1 = 5 。
//     注意利润不能是 7-1 = 6, 因为卖出价格需要大于买入价格；同时，你不能在买入前卖出股票。
// 
//
// 示例 2： 
//
// 
//输入：prices = [7,6,4,3,1]
//输出：0
//解释：在这种情况下, 没有交易完成, 所以最大利润为 0。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= prices.length <= 10⁵ 
// 0 <= prices[i] <= 10⁴ 
// 
//
// Related Topics 数组 动态规划 👍 4159 👎 0


import java.util.Arrays;

public class P121BestTimeToBuyAndSellStock {

    public static void main(String[] args) {
        Solution solution = new P121BestTimeToBuyAndSellStock().new Solution();
        check(solution, new int[]{7, 1, 5, 3, 6, 4}, 5);
        check(solution, new int[]{7, 6, 4, 3, 1}, 0);
        check(solution, new int[]{1, 2}, 1);
        check(solution, new int[]{2, 1}, 0);
        check(solution, new int[]{5}, 0);
        check(solution, new int[]{2, 4, 1}, 2);
        check(solution, new int[]{1, 2, 3, 4, 5}, 4);
        check(solution, new int[]{5, 4, 3, 2, 1}, 0);
        check(solution, new int[]{0, 0, 0}, 0);
        check(solution, new int[]{3, 3, 5, 0, 0, 3}, 3);
        check(solution, new int[]{2, 1, 4, 5, 7, 2, 4, 3}, 6);
        check(solution, new int[]{6, 1, 6, 4, 3, 5, 8, 2}, 7);
        check(solution, new int[]{1, 7, 5, 9}, 8);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] prices, int expected) {
        int actual = solution.maxProfit(prices);
        int actualBrute = solution.maxProfit1(prices);
        if (actual != expected || actualBrute != expected) {
            throw new AssertionError("prices=" + Arrays.toString(prices)
                    + ", expected=" + expected
                    + ", maxProfit=" + actual
                    + ", maxProfit1=" + actualBrute);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 一次遍历
         * <p>
         * 时间复杂度 O(n)
         * 空间复杂度 O(1)
         *
         * @param prices
         * @return
         */
        public int maxProfit(int[] prices) {
            // 最低价格
            int minprice = Integer.MAX_VALUE;
            //  最大利润
            int maxprofit = 0;
            for (int i = 0; i < prices.length; i++) {
                if (prices[i] < minprice) {
                    // 当前数小于最小数 更新最小数
                    minprice = prices[i];
                } else if (prices[i] - minprice > maxprofit) {
                    // 当前利润大于最大利润 更新最大利润
                    maxprofit = prices[i] - minprice;
                }
            }
            return maxprofit;
        }

        /**
         * 暴力破解
         * <p>
         * 时间复杂度 O(n^2)
         * 空间复杂度 O(1)
         *
         * @param prices
         * @return
         */
        public int maxProfit1(int[] prices) {
            int max = 0;
            for (int i = 0; i < prices.length; i++) {
                for (int j = i; j < prices.length; j++) {
                    max = Math.max(max, prices[j] - prices[i]);
                }
            }
            return max;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}