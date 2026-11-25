//假设你正在爬楼梯。需要 n 阶你才能到达楼顶。 
//
// 每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？ 
//
// 注意：给定 n 是一个正整数。 
//
// 示例 1： 
//
// 输入： 2
//输出： 2
//解释： 有两种方法可以爬到楼顶。
//1.  1 阶 + 1 阶
//2.  2 阶 
//
// 示例 2： 
//
// 输入： 3
//输出： 3
//解释： 有三种方法可以爬到楼顶。
//1.  1 阶 + 1 阶 + 1 阶
//2.  1 阶 + 2 阶
//3.  2 阶 + 1 阶
// 
// Related Topics 动态规划

package leetcode.editor.cn;

/**
 * 爬楼梯
 *
 * @author YY
 */
public class P70ClimbingStairs {
    public static void main(String[] args) {
        Solution sloution = new P70ClimbingStairs().new Solution();
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 滑动数组
         * 时间复杂度为 O(n)
         *
         * @param n
         * @return
         */
        public int climbStairs(int n) {

            if (n <= 2) {
                return n;
            }
            int i1 = 1;
            int i2 = 2;
            for (int i = 3; i <= n; i++) {
                int temp = i1 + i2;
                i1 = i2;
                i2 = temp;
            }
            return i2;

        }

        /**
         * 纯递归 会超时
         * 时间复杂度为 O(2^n)
         *
         * @param n
         * @return
         */
        public int climbStairs1(int n) {
            if (n == 1) {
                return 1;
            } else if (n == 2) {
                return 2;
            } else {
                return climbStairs1(n - 1) + climbStairs1(n - 2);
            }
        }

        /**
         * 记忆化递归
         * 时间复杂度为 O(n)
         *
         * @param n
         * @return
         */
        public int climbStairs3(int n) {
            int[] dp = new int[n + 1];
            return s(n, dp);
        }

        public int s(int n, int[] dp) {
            if (n == 1) {
                dp[1] = 1;
                return 1;
            }

            if (n == 2) {
                dp[2] = 2;
                return 2;
            }

            if (dp[n] != 0) return dp[n];
            dp[n] = s(n - 1, dp) + s(n - 2, dp);
            return dp[n];

        }

        /**
         * 记忆化搜索
         * 时间复杂度为 O(n)
         * <p>
         * (动态规划-1)[https://www.bilibili.com/video/BV1r84y1379W?spm_id_from=333.788.videopod.sections&vd_source=0ccb51b99ecf23cbea342276990235c4]
         *
         * @param n
         * @return
         */
        public int climbStairs4(int n) {
            if (n == 1) {
                return 1;
            }

            int[] dp = new int[n + 1];
            dp[1] = 1;
            dp[2] = 2;
            for (int i = 3; i <= n; i++) {
                dp[i] = dp[i - 1] + dp[i - 2];
            }
            return dp[n];
        }

    }
//leetcode submit region end(Prohibit modification and deletion)


}