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
         * 时间复杂度：O(n+nlogn)
         * 空间复杂度：O(n)
         *
         * @param nums
         * @return
         */
        public int longestConsecutive(int[] nums) {
            Arrays.sort(nums);
            int rst = Integer.MIN_VALUE;
            int len = 1;
            for (int i = 1; i < nums.length; i++) {
                if (nums[i] == nums[i - 1] + 1) {
                    len++;
                } else if (nums[i] == nums[i - 1]) {
                    continue;
                } else {
                    len = 1;
                }
                rst = Math.max(rst, len);
            }
            return rst;
        }

        /**
         * 时间复杂度：O(n)
         * 空间复杂度：O(n)
         *
         * @param nums
         * @return
         */
        public int longestConsecutive1(int[] nums) {
            // 去重 + 存储
            Set<Integer> set = new HashSet<>();
            for (int num : nums) { // O(n)
                set.add(num);
            }

            int rst = 0;
            // 遍历去重后的Set 不然会超时
            for (Integer num : set) { // O(n)
                if (set.contains(num - 1)) {
                    // 非首位 不处理
                    continue;
                }

                int len = 1;
                int cur = num;
                // 每个数字在while中最多被访问一次，所以所有while时间复杂度加起来也是：O(n)
                while (set.contains(cur + 1)) {
                    cur++;
                    len++;
                }
                rst = Math.max(rst, len);
            }
            return rst;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}