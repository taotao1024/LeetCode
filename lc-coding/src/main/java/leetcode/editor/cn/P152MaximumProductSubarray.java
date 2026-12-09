package leetcode.editor.cn;

import java.util.Arrays;

// 乘积最大子数组
//给你一个整数数组 nums ，请你找出数组中乘积最大的非空连续 子数组（该子数组中至少包含一个数字），并返回该子数组所对应的乘积。 
//
// 测试用例的答案是一个 32-位 整数。 
//
// 请注意，一个只包含一个元素的数组的乘积是这个元素的值。 
//
// 
//
// 示例 1: 
//
// 
//输入: nums = [2,3,-2,4]
//输出: 6
//解释: 子数组 [2,3] 有最大乘积 6。
// 
//
// 示例 2: 
//
// 
//输入: nums = [-2,0,-1]
//输出: 0
//解释: 结果不能为 2, 因为 [-2,-1] 不是子数组。 
//
// 
//
// 提示: 
//
// 
// 1 <= nums.length <= 2 * 10⁴ 
// -10 <= nums[i] <= 10 
// nums 的任何子数组的乘积都 保证 是一个 32-位 整数 
// 
//
// Related Topics 数组 动态规划 👍 2656 👎 0


public class P152MaximumProductSubarray {

    public static void main(String[] args) {
        Solution solution = new P152MaximumProductSubarray().new Solution();

        check(solution, new int[]{2, 3, -2, 4}, 6);
        check(solution, new int[]{-2, 0, -1}, 0);
        check(solution, new int[]{0}, 0);
        check(solution, new int[]{-2}, -2);
        check(solution, new int[]{1, 2, 3, 4}, 24);
        check(solution, new int[]{-1, -2, -3, -4}, 24);
        check(solution, new int[]{3, -1, 4}, 4);
        check(solution, new int[]{-2, 3, -4}, 24);
        check(solution, new int[]{2, 0, 2}, 2);
        check(solution, new int[]{0, 2}, 2);
        check(solution, new int[]{-2, -3, 0, -2, -40}, 80);
        check(solution, new int[]{5, -2, 0, -5, 2}, 5);
        check(solution, new int[]{-4, -3, -2}, 12);
        check(solution, new int[]{2, -5, -2, -4, 3}, 24);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] nums, int expected) {
        int actual = solution.maxProduct(nums);
        int actual2 = solution.maxProduct2(nums);

        if (actual != expected
                || actual2 != expected) {
            throw new AssertionError("expected=" + expected
                    + ", maxProduct=" + actual
                    + ", maxProduct2=" + actual2
                    + ", nums=" + Arrays.toString(nums));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 动态规划解法：同时维护“以当前位置结尾的最大乘积”和“最小乘积”。
         *
         * <p>因为数组中可能存在负数，最小乘积乘以一个负数后可能变成最大乘积，
         * 所以不能只维护最大值。</p>
         *
         * <p>状态定义：<br>
         * maxF 表示以当前位置结尾的连续子数组的最大乘积；<br>
         * minF 表示以当前位置结尾的连续子数组的最小乘积。</p>
         *
         * <p>状态转移：<br>
         * 遇到 nums[i] 时，新的最大值可能来自：<br>
         * 1. 前一个最大乘积 * nums[i]；<br>
         * 2. 前一个最小乘积 * nums[i]；<br>
         * 3. nums[i] 自身。</p>
         *
         * <p>时间复杂度：O(n)<br>
         * 空间复杂度：O(1)</p>
         *
         * @param nums 整数数组
         * @return 连续子数组的最大乘积
         */
        public int maxProduct(int[] nums) {
            // 初始时最大乘积和最小乘积都是第一个元素
            long maxF = nums[0], minF = nums[0];

            // 答案至少是第一个元素
            int ans = nums[0];
            int length = nums.length;

            // 从第二个元素开始更新状态
            for (int i = 1; i < length; ++i) {
                // 保存上一轮的最大值和最小值，避免更新 maxF 后影响 minF 的计算
                long mx = maxF, mn = minF;

                // 更新以 nums[i] 结尾的最大乘积
                maxF = Math.max(mx * nums[i], Math.max(nums[i], mn * nums[i]));

                // 更新以 nums[i] 结尾的最小乘积
                minF = Math.min(mn * nums[i], Math.min(nums[i], mx * nums[i]));

                // 防止最小乘积低于 int 下界后产生异常影响
                if (minF < Integer.MIN_VALUE) {
                    minF = nums[i];
                }

                // 更新全局最大值
                ans = Math.max((int) maxF, ans);
            }

            return ans;
        }

        /**
         * 正反向遍历解法。
         *
         * <p>遇到 0 时，乘积会被截断，因此正向遍历可以处理 0 左侧的子数组，
         * 反向遍历可以处理 0 右侧的子数组。</p>
         *
         * <p>核心思想：<br>
         * 在一个不包含 0 的区间内，最大乘积子数组一定是从区间左端或右端开始的连续段。
         * 所以分别从左往右、从右往左累乘，就能覆盖所有可能的最大值。</p>
         *
         * <p>时间复杂度：O(n)，正向和反向各遍历一次。<br>
         * 空间复杂度：O(1)</p>
         *
         * @param nums 整数数组
         * @return 连续子数组的最大乘积
         */
        public int maxProduct2(int[] nums) {
            int product = 1, n = nums.length;
            int max = nums[0];

            // 从左往右遍历，处理每个 0 左侧的连续区间
            for (int i = 0; i < n; i++) {
                product *= nums[i];
                max = Math.max(max, product);

                // 遇到 0 后，后续子数组不能跨越这个 0，重置乘积
                if (nums[i] == 0) {
                    product = 1;
                }
            }

            // 重置乘积，准备从右往左遍历
            product = 1;

            // 从右往左遍历，处理每个 0 右侧的连续区间
            for (int i = n - 1; i >= 0; i--) {
                product *= nums[i];
                max = Math.max(max, product);

                // 遇到 0 后，继续向左时需要重新开始计算乘积
                if (nums[i] == 0) {
                    product = 1;
                }
            }

            return max;
        }

        /**
         * 动态规划的简洁写法：维护当前位置结尾的最大乘积和最小乘积。
         *
         * <p>为什么需要维护最小乘积：<br>
         * 当遇到负数时，之前的最小乘积乘以负数可能变成新的最大乘积。
         * 例如 [-2, 3, -4]，以 -4 结尾的最大乘积来自最小乘积 -6 * -4 = 24。</p>
         *
         * <p>核心技巧：<br>
         * 如果当前数字 num 是负数，先交换 max 和 min，
         * 这样后面统一执行 max = max * num、min = min * num 即可。</p>
         *
         * <p>状态定义：<br>
         * max 表示以当前元素结尾的连续子数组最大乘积；<br>
         * min 表示以当前元素结尾的连续子数组最小乘积；<br>
         * ret 表示遍历过程中出现过的全局最大乘积。</p>
         *
         * <p>时间复杂度：O(n)<br>
         * 空间复杂度：O(1)</p>
         *
         * @param nums 整数数组
         * @return 连续子数组的最大乘积
         */
        public int maxProduct3(int[] nums) {
            // 乘法单位元，表示还没有乘以任何元素时的状态
            int min = 1;
            int max = 1;

            // 全局最大乘积，初始化为 int 最小值
            int ret = Integer.MIN_VALUE;

            for (int num : nums) {
                // 遇到负数时，最大乘积和最小乘积会互换：
                // 原来的最小乘积乘负数可能变成最大乘积
                if (num < 0) {
                    int temp = max;
                    max = min;
                    min = temp;
                }

                // 以 num 结尾的最小乘积：
                // 要么接在之前的最小乘积后面，要么从 num 自己重新开始
                min = Math.min(min * num, num);

                // 以 num 结尾的最大乘积：
                // 要么接在之前的最大乘积后面，要么从 num 自己重新开始
                max = Math.max(max * num, num);

                // 更新全局最大值
                    ret = Math.max(max, ret);
            }

            return ret;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}