package leetcode.editor.cn;

// 汇总区间
//给定一个 无重复元素 的 有序 整数数组 nums 。 
//
// 区间 [a,b] 是从 a 到 b（包含）的所有整数的集合。 
//
// 返回 恰好覆盖数组中所有数字 的 最小有序 区间范围列表 。也就是说，nums 的每个元素都恰好被某个区间范围所覆盖，并且不存在属于某个区间但不属于 
//nums 的数字 x 。 
//
// 列表中的每个区间范围 [a,b] 应该按如下格式输出： 
//
// 
// "a->b" ，如果 a != b 
// "a" ，如果 a == b 
// 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [0,1,2,4,5,7]
//输出：["0->2","4->5","7"]
//解释：区间范围是：
//[0,2] --> "0->2"
//[4,5] --> "4->5"
//[7,7] --> "7"
// 
//
// 示例 2： 
//
// 
//输入：nums = [0,2,3,4,6,8,9]
//输出：["0","2->4","6","8->9"]
//解释：区间范围是：
//[0,0] --> "0"
//[2,4] --> "2->4"
//[6,6] --> "6"
//[8,9] --> "8->9"
// 
//
// 
//
// 提示： 
//
// 
// 0 <= nums.length <= 20 
// -2³¹ <= nums[i] <= 2³¹ - 1 
// nums 中的所有值都 互不相同 
// nums 按升序排列 
// 
//
// Related Topics 数组 👍 499 👎 0


import java.util.ArrayList;
import java.util.List;

public class P228SummaryRanges {

    public static void main(String[] args) {
        Solution solution = new P228SummaryRanges().new Solution();
        solution.summaryRanges(new int[]{0, 1, 2, 4, 5, 7});
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 将升序且无重复的数组压缩为若干最小连续区间。
         *
         * @param nums 升序且无重复元素的整数数组
         * @return 区间字符串列表，单元素区间为 "a"，连续区间为 "a->b"
         */
        public List<String> summaryRanges(int[] nums) {
            List<String> res = new ArrayList<>();

            // 每次外层循环处理一个区间，i 指向当前区间的起点
            for (int i = 0; i < nums.length; ) {
                int start = i;

                // 向右扩展当前区间：相邻两个值相差 1 则属于同一区间
                // 转成 long 比较，避免 nums[i] + 1 超过 int 范围
                while (i + 1 < nums.length
                        && (long) nums[i + 1] == (long) nums[i] + 1) {
                    i++;
                }

                // start == i 表示当前区间只有一个元素
                if (start == i) {
                    res.add(String.valueOf(nums[start]));
                } else {
                    // 否则输出区间起点和终点
                    res.add(nums[start] + "->" + nums[i]);
                }

                // i 已停在区间末尾，前进一步作为下一个区间的起点
                i++;
            }

            return res;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}