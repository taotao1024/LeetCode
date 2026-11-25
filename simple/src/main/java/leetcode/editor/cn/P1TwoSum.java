//给定一个整数数组 nums 和一个目标值 target，请你在该数组中找出和为目标值的那 两个 整数，并返回他们的数组下标。 
//
// 你可以假设每种输入只会对应一个答案。但是，数组中同一个元素不能使用两遍。 
//
// 
//
// 示例:
//
// 给定 nums = [2, 7, 11, 15], target = 9
//
//因为 nums[0] + nums[1] = 2 + 7 = 9
//所以返回 [0, 1]
// 
// Related Topics 数组 哈希表

package leetcode.editor.cn;

import java.util.HashMap;
import java.util.Map;

/**
 * 两数之和
 *
 * @author YY
 */
public class P1TwoSum {
    public static void main(String[] args) {
        Solution sloution = new P1TwoSum().new Solution();
        sloution.twoSum(new int[]{2, 7, 11, 15}, 9);
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int[] twoSum(int[] nums, int target) {
            // 使用哈希表存储已经计算过的值
            Map<Integer, Integer> hashMap = new HashMap<>(nums.length - 1);
            for (int i = 0; i < nums.length; i++) {
                if (!hashMap.containsKey(target - nums[i])) {
                    hashMap.put(nums[i], i);
                } else {
                    return new int[]{hashMap.get(target - nums[i]), i};
                }
            }
            return new int[]{0};
        }
    }
//leetcode submit region end(Prohibit modification and deletion)
}