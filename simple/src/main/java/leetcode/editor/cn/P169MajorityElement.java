package leetcode.editor.cn;

// 多数元素
//给定一个大小为 n 的数组 nums ，返回其中的多数元素。多数元素是指在数组中出现次数 大于 ⌊ n/2 ⌋ 的元素。 
//
// 你可以假设数组是非空的，并且给定的数组总是存在多数元素。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [3,2,3]
//输出：3 
//
// 示例 2： 
//
// 
//输入：nums = [2,2,1,1,1,2,2]
//输出：2
// 
//
// 
//提示：
//
// 
// n == nums.length 
// 1 <= n <= 5 * 10⁴ 
// -10⁹ <= nums[i] <= 10⁹ 
// 输入保证数组中一定有一个多数元素。 
// 
//
// 
//
// 进阶：尝试设计时间复杂度为 O(n)、空间复杂度为 O(1) 的算法解决此问题。 
//
// Related Topics 数组 哈希表 分治 计数 排序 摩尔投票算法 👍 2756 👎 0


import java.util.HashMap;
import java.util.Map;

public class P169MajorityElement {

    public static void main(String[] args) {
        Solution solution = new P169MajorityElement().new Solution();
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int majorityElement(int[] nums) {
            int mid = nums.length / 2;

            if (mid < 1) {
                return nums[0];
            }

            Map<Integer, Integer> map = new HashMap<>();
            for (int i : nums) {
                if (!map.containsKey(i)) {
                    map.put(i, 1);
                } else {
                    if (map.get(i) + 1 > mid) {
                        return i;
                    }
                    map.put(i, map.get(i) + 1);
                }
            }
            return mid;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}