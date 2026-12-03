package leetcode.editor.cn;

// 最长连续序列
//给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。 
//
// 请你设计并实现时间复杂度为 O(n) 的算法解决此问题。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [100,4,200,1,3,2]
//输出：4
//解释：最长数字连续序列是 [1, 2, 3, 4]。它的长度为 4。 
//
// 示例 2： 
//
// 
//输入：nums = [0,3,7,2,5,8,4,6,0,1]
//输出：9
// 
//
// 示例 3： 
//
// 
//输入：nums = [1,0,1,2]
//输出：3
// 
//
// 
//
// 提示： 
//
// 
// 0 <= nums.length <= 10⁵ 
// -10⁹ <= nums[i] <= 10⁹ 
// 
//
// Related Topics 并查集 数组 哈希表 👍 3031 👎 0


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class P128LongestConsecutiveSequence {

    public static void main(String[] args) {
        Solution solution = new P128LongestConsecutiveSequence().new Solution();
        solution.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2});
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * @param nums
         * @return
         */
        public int longestConsecutive(int[] nums) {
            if (nums.length == 0) return 0;
            Arrays.sort(nums);
            int ans = 1;
            int cnt = 1;

            for (int i = 1; i < nums.length; ++i) {
                if (nums[i] == nums[i - 1]) {  // 重复数字，跳过
                    continue;
                }
                if (nums[i] == nums[i - 1] + 1) {  // 连续
                    ++cnt;
                } else { // 不连续
                    cnt = 1;
                }
                ans = Math.max(ans, cnt);
            }

            return ans;
        }

        /**
         * 哈希
         *
         * @param nums
         * @return
         */
        public int longestConsecutive1(int[] nums) {
            Set<Integer> set = new HashSet<Integer>();
            for (int i : nums) {
                set.add(i);
            }

            int ans = 0;
            for (Integer i : set) {
                if (!set.contains(i - 1)) {
                    int cur = 1;
                    int langth = 1;
                    // 首部
                    while (set.contains(i + cur)) {
                        cur++;
                        langth++;
                    }

                    ans = Math.max(langth, ans);
                }
            }
            return ans;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}