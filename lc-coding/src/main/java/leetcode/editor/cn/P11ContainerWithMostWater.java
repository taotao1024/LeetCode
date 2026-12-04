package leetcode.editor.cn;

import java.util.Arrays;

// 盛最多水的容器
//给定一个长度为 n 的整数数组 height 。有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i]) 。 
//
// 找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。 
//
// 返回容器可以储存的最大水量。 
//
// 说明：你不能倾斜容器。 
//
// 
//
// 示例 1： 
//
// 
//
// 
//输入：[1,8,6,2,5,4,8,3,7]
//输出：49 
//解释：图中垂直线代表输入数组 [1,8,6,2,5,4,8,3,7]。在此情况下，容器能够容纳水（表示为蓝色部分）的最大值为 49。 
//
// 示例 2： 
//
// 
//输入：height = [1,1]
//输出：1
// 
//
// 
//
// 提示： 
//
// 
// n == height.length 
// 2 <= n <= 10⁵ 
// 0 <= height[i] <= 10⁴ 
// 
//
// Related Topics 贪心 数组 双指针 👍 6154 👎 0


public class P11ContainerWithMostWater {

    public static void main(String[] args) {
        Solution solution = new P11ContainerWithMostWater().new Solution();

        check(solution, new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}, 49);
        check(solution, new int[]{1, 1}, 1);
        check(solution, new int[]{4, 3, 2, 1, 4}, 16);
        check(solution, new int[]{1, 2, 4, 3}, 4);
        check(solution, new int[]{0, 0}, 0);
        check(solution, new int[]{1, 2, 1}, 2);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] height, int expected) {
        int actual = solution.maxArea2(height);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected
                    + ", actual=" + actual
                    + ", height=" + Arrays.toString(height));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度 O(n)
         * 空间复杂度 O(1)
         *
         * @param height
         * @return
         */
        public int maxArea(int[] height) {
            int sum = Integer.MIN_VALUE;
            int l = 0;
            int r = height.length - 1;
            while (l < r) { // 时间复杂度 O(n)
                int h = Math.min(height[l], height[r]);
                int a = r - l;
                sum = Math.max(sum, h * a);

                if (height[r] > height[l]) {
                    l++;
                } else {
                    r--;
                }
            }
            return sum;
        }

        /**
         * 暴力破解
         * 时间复杂度 O(n^2)
         * 空间复杂度 O(1)
         *
         * @param height
         * @return
         */
        public int maxArea2(int[] height) {
            int sum = Integer.MIN_VALUE;
            for (int r = 0; r < height.length; r++) { // 时间复杂度 O(n^2)
                for (int l = r + 1; l < height.length; l++) {
                    int h = Math.min(height[l], height[r]);
                    sum = Math.max(sum, h * (l - r));
                }
            }
            return sum;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}