package leetcode.editor.cn;

// 完全平方数
//给你一个整数 n ，返回 和为 n 的完全平方数的最少数量 。 
//
// 完全平方数 是一个整数，其值等于另一个整数的平方；换句话说，其值等于一个整数自乘的积。例如，1、4、9 和 16 都是完全平方数，而 3 和 11 不是。
// 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 12
//输出：3 
//解释：12 = 4 + 4 + 4 
//
// 示例 2： 
//
// 
//输入：n = 13
//输出：2
//解释：13 = 4 + 9 
//
// 
//
// 提示： 
//
// 
// 1 <= n <= 10⁴ 
// 
//
// Related Topics 广度优先搜索 数学 动态规划 背包问题 完全背包 👍 2409 👎 0


import java.util.ArrayList;
import java.util.Arrays;

public class P279PerfectSquares {

    public static void main(String[] args) {
        Solution solution = new P279PerfectSquares().new Solution();

        check(solution, 12, 3);
        check(solution, 13, 2);
        check(solution, 1, 1);
        check(solution, 2, 2);
        check(solution, 3, 3);
        check(solution, 4, 1);
        check(solution, 9, 1);
        check(solution, 16, 1);
        check(solution, 27, 3);
        check(solution, 43, 3);
        check(solution, 50, 2);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int n, int expected) {
        int actual = solution.numSquares(n);
        if (actual != expected) {
            throw new AssertionError("n=" + n + ", expected=" + expected + ", actual=" + actual);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度：O(sqrt(n) + n + sqrt(n) + n*sqrt(n)) -> O(n*sqrt(n))
         * 空间复杂度：O(sqrt(n) + n) --> O(n)
         *
         * @param n
         * @return
         */
        public int numSquares(int n) {
            ArrayList<Integer> n2 = new ArrayList<>(); // 空间复杂度 O(sqrt(n)
            // 这里一定要从1开始 避免越界
            for (int i = 1; i * i <= n; i++) { // 时间复杂度 O(sqrt(n))
                n2.add(i * i);
            }

            // sum[i] 表示组成整数 i 所需的最少完全平方数个数
            int[] sum = new int[n + 1];
            Arrays.fill(sum, Integer.MAX_VALUE);  // 时间复杂度 O(n)

            sum[0] = 0;

            // 本身是完全平方数的数字，答案都是 1
            for (int square : n2) { // 时间复杂度 O(sqrt(n))
                // 这里多余了 当 i == square 时 sum[0] = 0
                // sum[square] = 1;
            }

            // 枚举每个整数 i，再枚举可以使用的平方数
            for (int i = 1; i <= n; i++) { // 时间复杂度 O(n)
                for (int square : n2) { // 空间复杂度 O(sqrt(n)
                    if (square > i) {
                        break;
                    }

                    sum[i] = Math.min(sum[i], sum[i - square] + 1);
                }
            }

            return sum[n];
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}