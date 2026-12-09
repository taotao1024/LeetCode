package leetcode.editor.cn;

// 单词拆分
//给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。 
//
// 注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以重复使用。 
//
// 
//
// 示例 1： 
//
// 
//输入: s = "leetcode", wordDict = ["leet", "code"]
//输出: true
//解释: 返回 true 因为 "leetcode" 可以由 "leet" 和 "code" 拼接成。
// 
//
// 示例 2： 
//
// 
//输入: s = "applepenapple", wordDict = ["apple", "pen"]
//输出: true
//解释: 返回 true 因为 "applepenapple" 可以由 "apple" "pen" "apple" 拼接成。
//     注意，你可以重复使用字典中的单词。
// 
//
// 示例 3： 
//
// 
//输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
//输出: false
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 300 
// 1 <= wordDict.length <= 1000 
// 1 <= wordDict[i].length <= 20 
// s 和 wordDict[i] 仅由小写英文字母组成 
// wordDict 中的所有字符串 互不相同 
// 
//
// Related Topics 字典树 记忆化 数组 哈希表 字符串 动态规划 Brute-Force Search 👍 3044 👎 0


import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class P139WordBreak {

    public static void main(String[] args) {
        Solution solution = new P139WordBreak().new Solution();

        check(solution, "leetcode", Arrays.asList("leet", "code"), true);
        check(solution, "applepenapple", Arrays.asList("apple", "pen"), true);
        check(solution, "catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat"), false);
        check(solution, "a", Arrays.asList("a"), true);
        check(solution, "a", Arrays.asList("b"), false);
        check(solution, "abcd", Arrays.asList("a", "abc", "b", "cd"), true);
        check(solution, "bars", Arrays.asList("bar", "b", "a", "rs"), true);
        check(solution, "aaaaaaa", Arrays.asList("aaaa", "aa"), false);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, String s, List<String> wordDict, boolean expected) {
        boolean actual = solution.wordBreak(s, wordDict);
        boolean optimized = solution.wordBreak1(s, wordDict);
        boolean optimized2 = solution.wordBreak2(s, wordDict);

        if (actual != expected || optimized != expected || optimized2 != expected) {
            throw new AssertionError("s=\"" + s + "\", wordDict=" + wordDict
                    + ", expected=" + expected
                    + ", wordBreak=" + actual
                    + ", wordBreak1=" + optimized
                    + ", wordBreak2=" + optimized2);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    public class Solution {
        /**
         * 时间复杂度：O(n^2)
         * 空间复杂度：O(n)
         *
         * @param s
         * @param wordDict
         * @return
         */
        public boolean wordBreak(String s, List<String> wordDict) {
            // dp[i] 表示字符串 s 的前 i 个字符，也就是 s[0, i)，能否被 wordDict 拆分
            boolean[] dp = new boolean[s.length() + 1]; // 空间复杂度：O(n)
            dp[0] = true;

            for (int i = 1; i <= s.length(); i++) { // 时间复杂度：O(n^2)
                for (int j = 0; j < i; j++) { // 时间复杂度：O(n)
                    for (String ss : wordDict) { // 时间复杂度：O(m)
                        // 关键：前缀必须已经可以被拆分
                        // dp[j] ：前缀可以被拆分
                        // wordDictSet.contains(s.substring(j, i)) 当前子串是单词
                        if (dp[j] && ss.equals(s.substring(j, i))) {
                            dp[i] = true;
                            break;
                        }
                    }
                }
            }
            return dp[s.length()];
        }

        /**
         * HashSet + 长度剪枝。
         *
         * <p>不再枚举所有 j，而是只枚举字典中出现过的单词长度。
         * dp[i] 表示 s[0, i) 是否可以被字典拆分。</p>
         */
        public boolean wordBreak1(String s, List<String> wordDict) {
            Set<String> dict = new HashSet<>(wordDict);

            boolean[] hasLength = new boolean[s.length() + 1];
            int maxLen = 0;

            for (String word : wordDict) {
                if (word.length() <= s.length()) {
                    hasLength[word.length()] = true;
                    maxLen = Math.max(maxLen, word.length());
                }
            }

            boolean[] dp = new boolean[s.length() + 1];
            dp[0] = true;

            for (int i = 1; i <= s.length(); i++) {
                for (int len = 1; len <= maxLen && len <= i; len++) {
                    if (!hasLength[len]) {
                        continue;
                    }

                    int start = i - len;
                    if (dp[start] && dict.contains(s.substring(start, i))) {
                        dp[i] = true;
                        break;
                    }
                }
            }

            return dp[s.length()];
        }

        public boolean wordBreak2(String s, List<String> wordDict) {
            TrieNode root = new TrieNode();

            for (String word : wordDict) {
                TrieNode node = root;
                for (int i = 0; i < word.length(); i++) {
                    char ch = word.charAt(i);
                    node = node.children.computeIfAbsent(ch, key -> new TrieNode());
                }
                node.isWord = true;
            }

            boolean[] dp = new boolean[s.length() + 1];
            dp[0] = true;

            for (int i = 0; i < s.length(); i++) {
                if (!dp[i]) {
                    continue;
                }

                TrieNode node = root;
                for (int j = i; j < s.length(); j++) {
                    char ch = s.charAt(j);
                    node = node.children.get(ch);

                    if (node == null) {
                        break;
                    }

                    if (node.isWord) {
                        dp[j + 1] = true;
                    }
                }
            }

            return dp[s.length()];
        }

        private class TrieNode {
            Map<Character, TrieNode> children = new HashMap<>();
            boolean isWord;
        }
    }

//leetcode submit region end(Prohibit modification and deletion)

}