package leetcode.editor.cn;

// 找到小镇的法官
//小镇里有 n 个人，按从 1 到 n 的顺序编号。传言称，这些人中有一个暗地里是小镇法官。 
//
// 如果小镇法官真的存在，那么： 
//
// 
// 小镇法官不会信任任何人。 
// 每个人（除了小镇法官）都信任这位小镇法官。 
// 只有一个人同时满足属性 1 和属性 2 。 
// 
//
// 给你一个数组 trust ，其中 trust[i] = [ai, bi] 表示编号为 ai 的人信任编号为 bi 的人。 
//
// 如果小镇法官存在并且可以确定他的身份，请返回该法官的编号；否则，返回 -1 。 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 2, trust = [[1,2]]
//输出：2
// 
//
// 示例 2： 
//
// 
//输入：n = 3, trust = [[1,3],[2,3]]
//输出：3
// 
//
// 示例 3： 
//
// 
//输入：n = 3, trust = [[1,3],[2,3],[3,1]]
//输出：-1
// 
//
// 
//
// 提示： 
//
// 
// 1 <= n <= 1000 
// 0 <= trust.length <= 10⁴ 
// trust[i].length == 2 
// trust 中的所有trust[i] = [ai, bi] 互不相同 
// ai != bi 
// 1 <= ai, bi <= n 
// 
//
// Related Topics 图 数组 哈希表 👍 395 👎 0


import java.util.HashMap;

public class P997FindTheTownJudge {

    public static void main(String[] args) {
        Solution solution = new P997FindTheTownJudge().new Solution();
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度 O(2n)
         * 空间复杂度 O(n)
         * @param n
         * @param trust
         * @return
         */
        public int findJudge(int n, int[][] trust) {
            // 每一个人出现的次数
            HashMap<Integer, Integer> s1 = new HashMap<>(); // 空间复杂的 O(n)
            // 每一个人被信任的次数
            HashMap<Integer, Integer> s2 = new HashMap<>(); // 空间复杂的 O(n)

            for (int i = 0; i < trust.length; i++) { // 时间复杂度 O(n)
                s1.put(trust[i][0], s1.getOrDefault(trust[i][0], 0) + 1);
                s2.put(trust[i][1], s2.getOrDefault(trust[i][1], 0) + 1);
            }

            for (int i = 1; i < n + 1; i++) { // 时间复杂度 O(n)
                if (!s1.containsKey(i) && s2.containsKey(i) && s2.get(i) == n - 1) {
                    return i;
                }
            }

            return -1;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}