package leetcode.editor.cn;

import java.util.Arrays;
import java.util.Stack;

// 接雨水
//给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水。 
//
// 
//
// 示例 1： 
//
// 
//
// 
//输入：height = [0,1,0,2,1,0,1,3,2,1,2,1]
//输出：6
//解释：上面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）。 
// 
//
// 示例 2： 
//
// 
//输入：height = [4,2,0,3,2,5]
//输出：9
// 
//
// 
//
// 提示： 
//
// 
// n == height.length 
// 1 <= n <= 2 * 10⁴ 
// 0 <= height[i] <= 10⁵ 
// 
//
// Related Topics 栈 数组 双指针 动态规划 单调栈 👍 6496 👎 0


public class P42TrappingRainWater {

    public static void main(String[] args) {
        Solution solution = new P42TrappingRainWater().new Solution();

        check(solution, new int[]{1, 2, 0, 4, 1, 3}, 4);
        check(solution, new int[]{4, 2, 0, 3, 2, 5}, 9);
        check(solution, new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}, 6);
        check(solution, new int[]{}, 0);
        check(solution, new int[]{1}, 0);
        check(solution, new int[]{1, 0, 1}, 1);
        check(solution, new int[]{2, 0, 2}, 2);
        check(solution, new int[]{1, 2, 1}, 0);
        check(solution, new int[]{5, 4, 3, 2, 1}, 0);
        check(solution, new int[]{0, 0, 0, 0}, 0);
        check(solution, new int[]{4, 2, 3}, 1);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] height, int expected) {
        int actual = solution.trap2(height);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected
                    + ", actual=" + actual
                    + ", height=" + Arrays.toString(height));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 动态规划
         * 时间复杂度 O(3n)
         * 空间复杂度 O(2n)
         *
         * @param height
         * @return
         */
        public int trap(int[] height) {

            int[] left_max_arr = new int[height.length]; // 空间复杂度 O(n)
            int[] right_max_arr = new int[height.length]; // 空间复杂度 O(n)
            int left_max = Integer.MIN_VALUE;
            int right_max = Integer.MIN_VALUE;

            for (int i = 0; i < height.length; i++) { // 时间复杂度 O(n)
                left_max = Math.max(left_max, height[i]);
                left_max_arr[i] = left_max;
            }

            for (int i = height.length - 1; i > -1; i--) { // 时间复杂度 O(n)
                right_max = Math.max(right_max, height[i]);
                right_max_arr[i] = right_max;
            }

            int sum = 0;
            for (int i = 0; i < height.length; i++) { // 时间复杂度 O(n)
                int min = Math.min(left_max_arr[i], right_max_arr[i]);
                if (min > height[i]) {
                    sum += min - height[i];
                }
            }
            return sum;
        }

        /**
         * 单调栈
         * 时间复杂度 O(2n)
         * 空间复杂度 O(n)
         *
         * @param height
         * @return
         */
        public int trap2(int[] height) {
            Stack<Integer> stack = new Stack<>();
            int sum = 0;
            for (int i = 0; i < height.length; i++) {
                while (!stack.empty() && height[i] > height[stack.peek()]) { // while()循环总数为n
                    Integer pop = stack.pop();
                    if (stack.empty()) {
                        // 避免左边界为空
                        break;
                    }
                    // 积水宽度 = 当前元素(积水有边界) 与 现在栈顶元素(积水左边界)的距离
                    int d = i - stack.peek() - 1;
                    int h = Math.min(height[i], height[stack.peek()]) - height[pop];
                    sum += d * h;
                }
                stack.push(i);
            }

            return sum;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}