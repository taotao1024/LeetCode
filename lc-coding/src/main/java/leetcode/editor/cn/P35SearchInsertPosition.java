// 给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在
// 于数组中，返回它将会被按顺序插入的位置。
//
// 你可以假设数组中无重复元素。 
//
// 示例 1: 
//
// 输入: [1,3,5,6], 5
//输出: 2
// 
//
// 示例 2: 
//
// 输入: [1,3,5,6], 2
//输出: 1
// 
//
// 示例 3: 
//
// 输入: [1,3,5,6], 7
//输出: 4
// 
//
// 示例 4: 
//
// 输入: [1,3,5,6], 0
//输出: 0
// 
// Related Topics 数组 二分查找

package leetcode.editor.cn;

/**
 * 搜索插入位置
 *
 * @author YY
 */
public class P35SearchInsertPosition {
    public static void main(String[] args) {
        Solution sloution = new P35SearchInsertPosition().new Solution();
        sloution.searchInsert2(new int[]{1, 3, 5, 6}, 5);
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        // 暴力破解
        public int searchInsert(int[] nums, int target) {
            int index = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] < target) {
                    index++;
                }
            }
            return index;
        }

        /**
         * 二分法 模板代码
         * <p>
         * (二分查找-1)[https://www.bilibili.com/video/BV1d54y1q7k7/?vd_source=e6ff14c454e378aba18508320c5b7a05]
         * (二分查找-2)[https://www.bilibili.com/video/BV1fA411z7ru/?spm_id_from=333.788.comment.all.click&vd_source=0ccb51b99ecf23cbea342276990235c4]
         *
         * @param nums
         * @param target
         * @return
         */
        public int searchInsert2(int[] nums, int target) {
            int l = -1, r = nums.length, mid = 0;
            while (l + 1 != r) {
                mid = (l + r) / 2;
                if (nums[mid] < target) {
                    l = mid;
                } else {
                    r = mid;
                }
            }
            return r;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)


}