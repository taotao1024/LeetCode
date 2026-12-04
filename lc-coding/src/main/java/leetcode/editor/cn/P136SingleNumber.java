//给定一个非空整数数组，除了某个元素只出现一次以外，其余每个元素均出现两次。找出那个只出现了一次的元素。 
//
// 说明： 
//
// 你的算法应该具有线性时间复杂度。 你可以不使用额外空间来实现吗？ 
//
// 示例 1: 
//
// 输入: [2,2,1]
//输出: 1
// 
//
// 示例 2: 
//
// 输入: [4,1,2,1,2]
//输出: 4 
// Related Topics 位运算 哈希表

package leetcode.editor.cn;

import java.util.Arrays;

/**
 * 只出现一次的数字
 *
 * @author YY
 */
public class P136SingleNumber {
    public static void main(String[] args) {
        Solution sloution = new P136SingleNumber().new Solution();
        sloution.singleNumber1(new int[]{4, 1, 2, 1, 2});
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 位运算
         *
         * @param nums
         * @return
         */
        public int singleNumber(int[] nums) {
            int rst = 0;
            for (int i = 0; i < nums.length; i++) {
                rst = rst ^ nums[i];
            }
            return rst;
        }


        /**
         * 比较
         *
         * @param nums 数组
         * @return
         */
        public int singleNumber1(int[] nums) {
            Arrays.sort(nums);
            for (int i = 0; i < nums.length; i++) {
                if (i == nums.length - 1) {
                    return nums[i];
                }
                if (nums[i] == nums[i + 1]) {
                    i++;
                } else {
                    return nums[i];
                }
            }
            return -1;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)


}