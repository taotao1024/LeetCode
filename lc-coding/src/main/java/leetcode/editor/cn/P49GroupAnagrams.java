package leetcode.editor.cn;

// 字母异位词分组
//给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。 
//
// 
//
// 示例 1: 
//
// 
// 输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"] 
// 
//
// 输出: [["bat"],["nat","tan"],["ate","eat","tea"]] 
//
// 解释： 
//
// 
// 在 strs 中没有字符串可以通过重新排列来形成 "bat"。 
// 字符串 "nat" 和 "tan" 是字母异位词，因为它们可以重新排列以形成彼此。 
// 字符串 "ate" ，"eat" 和 "tea" 是字母异位词，因为它们可以重新排列以形成彼此。 
// 
//
// 示例 2: 
//
// 
// 输入: strs = [""] 
// 
//
// 输出: [[""]] 
//
// 示例 3: 
//
// 
// 输入: strs = ["a"] 
// 
//
// 输出: [["a"]] 
//
// 
//
// 提示： 
//
// 
// 1 <= strs.length <= 10⁴ 
// 0 <= strs[i].length <= 100 
// strs[i] 仅包含小写字母 
// 
//
// Related Topics 数组 哈希表 字符串 排序 👍 2897 👎 0


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P49GroupAnagrams {

    public static void main(String[] args) {
        Solution solution = new P49GroupAnagrams().new Solution();
        solution.groupAnagrams1(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度：O(NKlogK)
         * - Arrays.sort(sc) = klogk
         * - for() = n
         * 空间复杂度：O(NK)
         * - n个字母 k表示字母长度
         *
         * @param strs
         * @return
         */
        public List<List<String>> groupAnagrams(String[] strs) {
            Map<String, List<String>> map = new HashMap<>();
            for (String s : strs) {
                char[] sc = s.toCharArray();
                Arrays.sort(sc);
                if (map.containsKey(new String(sc))) {
                    map.get(new String(sc)).add(s);
                } else {
                    List l = new ArrayList<String>();
                    l.add(s);
                    map.put(new String(sc), l);
                }
            }
            return new ArrayList<>(map.values());
        }

        /**
         * 时间复杂度：O(n*(k+26))
         * - for(k) = k
         * - for(int[]) = 26
         * - for(strs[]) = n
         * 空间复杂度：O(N(K+26))
         * - n个字母 k表示字母长度
         *
         * @param strs
         * @return
         */
        public List<List<String>> groupAnagrams1(String[] strs) {
            Map<String, List<String>> map = new HashMap<>();
            int[] ints = new int[26];
            for (String s : strs) {
                Arrays.fill(ints, 0);
                for (int i = 0; i < s.length(); i++) {
                    ints[s.charAt(i) - 'a'] += 1;
                }

                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < 26; i++) {
                    if (ints[i] > 0) {
                        sb.append((char) (i + 'a'));
                        sb.append(ints[i]);
                    }
                }

                List<String> list = map.getOrDefault(sb.toString(), new ArrayList<String>());
                list.add(s);
                map.put(sb.toString(), list);
            }
            return new ArrayList<>(map.values());
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}