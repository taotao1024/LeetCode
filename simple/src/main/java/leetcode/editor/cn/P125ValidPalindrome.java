package leetcode.editor.cn;

// 验证回文串
//如果在将所有大写字符转换为小写字符、并移除所有非字母和非数字字符之后，短语正着读和反着读都一样。则可以认为该短语是一个 回文串 。 
//
// 字母和数字都属于字母数字字符。 
//
// 给你一个字符串 s，如果它是 回文串 ，返回 true ；否则，返回 false 。 
//
// 
//
// 示例 1： 
//
// 
//输入: s = "A man, a plan, a canal: Panama"
//输出：true
//解释："amanaplanacanalpanama" 是回文串。
// 
//
// 示例 2： 
//
// 
//输入：s = "race a car"
//输出：false
//解释："raceacar" 不是回文串。
// 
//
// 示例 3： 
//
// 
//输入：s = " "
//输出：true
//解释：在移除非字母数字字符之后，s 是一个空字符串 "" 。
//由于空字符串正着反着读都一样，所以是回文串。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 2 * 10⁵ 
// s 仅由可打印的 ASCII 字符组成 
// 
//
// Related Topics 双指针 字符串 👍 901 👎 0


public class P125ValidPalindrome {

    public static void main(String[] args) {
        Solution solution = new P125ValidPalindrome().new Solution();
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 筛选+判断
         *
         * @param s 字符串
         * @return
         */
        public boolean isPalindrome(String s) {
            // 过滤大小写、数子
            s = s.toLowerCase();
            StringBuilder ss = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                if (Character.isLetterOrDigit(s.charAt(i))) {
                    ss.append(s.charAt(i));
                }
            }
            // 翻转字符串
            StringBuffer sss = new StringBuffer(ss).reverse();
            // 求翻转后与翻转前是否相等
            return ss.toString().equals(sss.toString());
        }

        /**
         * 双指针
         *
         * @param s 字符串
         * @return
         */
        public boolean isPalindrome1(String s) {
            StringBuffer sgood = new StringBuffer();
            int length = s.length();
            for (int i = 0; i < length; i++) {
                char ch = s.charAt(i);
                if (Character.isLetterOrDigit(ch)) {
                    sgood.append(Character.toLowerCase(ch));
                }
            }

            int left = 0, right = sgood.length() - 1;
            while (left < right) {
                if (sgood.charAt(left) != sgood.charAt(right)) {
                    return false;
                }
                ++left;
                --right;
            }
            return true;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}