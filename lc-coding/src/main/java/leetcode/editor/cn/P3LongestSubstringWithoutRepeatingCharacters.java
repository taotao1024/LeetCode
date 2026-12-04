package leetcode.editor.cn;

// 无重复字符的最长子串
//给定一个字符串 s ，请你找出其中不含有重复字符的 最长 子串 的长度。 
//
// 
//
// 示例 1: 
//
// 
//输入: s = "abcabcbb"
//输出: 3 
//解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。注意 "bca" 和 "cab" 也是正确答案。
// 
//
// 示例 2: 
//
// 
//输入: s = "bbbbb"
//输出: 1
//解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
// 
//
// 示例 3: 
//
// 
//输入: s = "pwwkew"
//输出: 3
//解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
//     请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。
// 
//
// 
//
// 提示： 
//
// 
// 0 <= s.length <= 10⁵ 
// s 由英文字母、数字、符号和空格组成 
// 
//
// Related Topics 哈希表 字符串 滑动窗口 👍 11731 👎 0


import java.util.HashSet;
import java.util.Set;

public class P3LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {
        Solution solution = new P3LongestSubstringWithoutRepeatingCharacters().new Solution();

        check(solution, "abcabcbb", 3);
        check(solution, "bbbbb", 1);
        check(solution, "pwwkew", 3);
        check(solution, "", 0);
        check(solution, "au", 2);
        check(solution, "dvdf", 3);
        check(solution, "abba", 2);
        check(solution, " ", 1);
        check(solution, "a b c", 3);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, String s, int expected) {
        int actual = solution.lengthOfLongestSubstring2(s);
        if (actual != expected) {
            throw new AssertionError("s=\"" + s + "\", expected=" + expected + ", actual=" + actual);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        public int lengthOfLongestSubstring(String s) {
            int[] index = new int[128]; // 记录每个字符最后一次出现的位置 +1
            int maxLen = 0;
            int left = 0;

            for (int right = 0; right < s.length(); right++) {
                char ch = s.charAt(right);
                left = Math.max(left, index[ch]);
                maxLen = Math.max(maxLen, right - left + 1);
                index[ch] = right + 1;
            }

            return maxLen;
        }

        /**
         * 涉及到字串的问题 需要收缩滑动窗口进行收缩
         * <p>
         * 以 (a)bcabcbb 开始的最长字符串为 (abc)abcbb；
         * 以 a(b)cabcbb 开始的最长字符串为 a(bca)bcbb；
         * 以 ab(c)abcbb 开始的最长字符串为 ab(cab)cbb；
         * 以 abc(a)bcbb 开始的最长字符串为 abc(abc)bb；
         * 以 abca(b)cbb 开始的最长字符串为 abca(bc)bb；
         * 以 abcab(c)bb 开始的最长字符串为 abcab(cb)b；
         * 以 abcabc(b)b 开始的最长字符串为 abcabc(b)b；
         * 以 abcabcb(b) 开始的最长字符串为 abcabcb(b)。
         *
         * @param s
         * @return
         */
        public int lengthOfLongestSubstring2(String s) {
            //滑动窗口
            char[] ss = s.toCharArray();
            // 哈希集合，记录每个字符是否出现过
            Set<Character> set = new HashSet<>();
            int res = 0;//结果
            for (int left = 0, right = 0; right < s.length(); right++) {// 每一轮右端点都扩一个。
                char ch = ss[right];//right指向的元素，也是当前要考虑的元素
                while (set.contains(ch)) {//set中有ch，则缩短左边界，同时从set集合出元素
                    set.remove(ss[left]);
                    left++;
                }
                set.add(ch);//别忘。将当前元素加入。
                res = Math.max(res, right - left + 1);//计算当前不重复子串的长度。
            }
            return res;
        }

        /**
         * 暴力破解
         * 时间复杂度 O(n^3)
         * 空间复杂度 O(n)
         *
         * @param s
         * @return
         */
        public int lengthOfLongestSubstring3(String s) {
            int max = 0;

            // 枚举子串起点
            for (int left = 0; left < s.length(); left++) {
                Set<Character> set = new HashSet<>();

                // 从起点开始向右扩展子串
                for (int right = left; right < s.length(); right++) {
                    char c = s.charAt(right);

                    // 当前字符已经出现过，说明从 left 开始的更长子串一定也有重复
                    if (set.contains(c)) {
                        break;
                    }

                    set.add(c);
                    max = Math.max(max, right - left + 1);
                }
            }
            return max;

        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}