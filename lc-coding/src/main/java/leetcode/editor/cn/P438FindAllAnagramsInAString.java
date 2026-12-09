package leetcode.editor.cn;

// 找到字符串中所有字母异位词
//给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。 
//
// 
//
// 示例 1: 
//
// 
//输入: s = "cbaebabacd", p = "abc"
//输出: [0,6]
//解释:
//起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
//起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
// 
//
// 示例 2: 
//
// 
//输入: s = "abab", p = "ab"
//输出: [0,1,2]
//解释:
//起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。
//起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。
//起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。
// 
//
// 
//
// 提示: 
//
// 
// 1 <= s.length, p.length <= 3 * 10⁴ 
// s 和 p 仅包含小写字母 
// 
//
// Related Topics 哈希表 字符串 滑动窗口 👍 2069 👎 0


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P438FindAllAnagramsInAString {

    public static void main(String[] args) {
        Solution solution = new P438FindAllAnagramsInAString().new Solution();

        check(solution, "cbaebabacd", "abc", Arrays.asList(0, 6));
        check(solution, "abab", "ab", Arrays.asList(0, 1, 2));
        check(solution, "abc", "abc", Arrays.asList(0));
        check(solution, "abc", "abcd", Arrays.asList());
        check(solution, "baa", "aa", Arrays.asList(1));
        check(solution, "aaab", "aab", Arrays.asList(1));
        check(solution, "aaaaaaaa", "aaaa", Arrays.asList(0, 1, 2, 3, 4));
        check(solution, "ab", "b", Arrays.asList(1));
        check(solution, "abcdef", "g", Arrays.asList());

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, String s, String p, List<Integer> expected) {
        List<Integer> actual = solution.findAnagrams(s, p);
        if (!actual.equals(expected)) {
            throw new AssertionError("s=\"" + s + "\", p=\"" + p
                    + "\", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度：O(2n+m) = O()
         * 空间复杂度：O(1) 不计返回结果
         *
         * @param s
         * @param p
         * @return
         */
        public List<Integer> findAnagrams(String s, String p) {
            // 标记
            int[] sCount = new int[26];
            int[] pCount = new int[26];
            // 按照p字符数组的长度去遍历
            for (int i = 0; i < p.length(); i++) { // 时间复杂度 O(m)
                // p.chartAt(i)得到此处的字母 "a"，得到该字母的索引，++表示统计该字母的出现次数。
                ++pCount[p.charAt(i) - 'a'];
            }

            List<Integer> rst = new ArrayList<Integer>();
            // 外层循环 双指针
            for (int left = 0, right = 0; right < s.length(); right++) { // 时间复杂度 O(n)
                sCount[s.charAt(right) - 'a']++;
                // 内循环 收缩滑动数组 保证滑动窗口中元素数量与p.length相同
                while (left <= right && right - left + 1 == p.length()) { // 时间复杂度 O(n)
                    if (Arrays.equals(sCount, pCount)) {
                        rst.add(left);
                    }
                    sCount[s.charAt(left) - 'a']--;
                    // left指针右移
                    left++;
                }
            }

            return rst;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}