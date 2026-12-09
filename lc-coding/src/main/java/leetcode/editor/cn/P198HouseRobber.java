package leetcode.editor.cn;

import java.util.Arrays;

// 打家劫舍
//你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上
//被小偷闯入，系统会自动报警。 
//
// 给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。 
//
// 
//
// 示例 1： 
//
// 
//输入：[1,2,3,1]
//输出：4
//解释：偷窃 1 号房屋 (金额 = 1) ，然后偷窃 3 号房屋 (金额 = 3)。
//     偷窃到的最高金额 = 1 + 3 = 4 。 
//
// 示例 2： 
//
// 
//输入：[2,7,9,3,1]
//输出：12
//解释：偷窃 1 号房屋 (金额 = 2), 偷窃 3 号房屋 (金额 = 9)，接着偷窃 5 号房屋 (金额 = 1)。
//     偷窃到的最高金额 = 2 + 9 + 1 = 12 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 100 
// 0 <= nums[i] <= 400 
// 
//
// Related Topics 数组 动态规划 👍 3603 👎 0


public class P198HouseRobber {

    public static void main(String[] args) {
        Solution solution = new P198HouseRobber().new Solution();

        check(solution, new int[]{2, 1}, 2);
        check(solution, new int[]{1, 2}, 2);
        check(solution, new int[]{1, 2, 3, 1}, 4);
        check(solution, new int[]{2, 7, 9, 3, 1}, 12);
        check(solution, new int[]{}, 0);
        check(solution, new int[]{5}, 5);
        check(solution, new int[]{0, 0, 0}, 0);
        check(solution, new int[]{2, 1, 1, 2}, 4);
        check(solution, new int[]{4, 1, 1, 4}, 8);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] nums, int expected) {
        int actual = solution.rob1(nums);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected
                    + ", actual=" + actual
                    + ", nums=" + Arrays.toString(nums));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 递归
         * <p>
         * 空间复杂度 O(n^2)
         * 空间复杂度 O(n)
         *
         * @param nums
         * @return
         */
        public int rob(int[] nums) {
            if (nums.length == 0) {
                return 0;
            }
            return df(nums, 0);
        }

        int df(int[] nums, int i) {
            if (i > nums.length - 1) {
                return 0;
            }
            return Math.max(df(nums, i + 1), df(nums, i + 2) + nums[i]);
        }


        /**
         * 递归+备忘录
         * <p>
         * 空间复杂度 O(2n) --> (n)
         * 空间复杂度 O(n)
         *
         * @param nums
         * @return
         */
        public int rob1(int[] nums) {
            if (nums.length == 0) {
                return 0;
            }

            int len = nums.length;
            int[] rst = new int[len]; // 空间复杂度 O(n)
            // nums[i] 非负，结果不会是 -1，因此用 -1 表示“尚未计算”
            Arrays.fill(rst, -1); // 空间复杂度 O(n)

            // rst[i] 表示偷到 nums[i] 为止能获得的最大金额
            rst[0] = nums[0];
            if (len > 1) {
                rst[1] = Math.max(nums[0], nums[1]);
            }

            return df1(nums, len - 1, rst); // 空间复杂度 O(n)
        }

        int df1(int[] nums, int i, int[] rst) {
            if (i < 0) {
                return 0;
            }
            if (rst[i] != -1) {
                return rst[i];
            }

            // 不偷 nums[i]：dp[i - 1]
            // 偷  nums[i]：dp[i - 2] + nums[i]
            rst[i] = Math.max(df1(nums, i - 1, rst), df1(nums, i - 2, rst) + nums[i]);
            return rst[i];
        }

        /**
         * 动态规划
         * <p>
         * 空间复杂度 O(2n) --> (n)
         * 空间复杂度 O(n)
         *
         * @param nums
         * @return
         */
        public int rob2(int[] nums) {
            int len = nums.length;
            if (len == 1) {
                return nums[0];
            }
            if (len == 0) {
                return 0;
            }
            int[] rst = new int[len];
            Arrays.fill(rst, -1); // 空间复杂度 O(n)
            rst[0] = nums[0];
            rst[1] = Math.max(nums[0], nums[1]);
            for (int i = 2; i < len; i++) {
                rst[i] = Math.max(rst[i - 1], rst[i - 2] + nums[i]);
            }
            return rst[len - 1];
        }


    }
//leetcode submit region end(Prohibit modification and deletion)

}