package leetcode.editor.cn;

// 滑动窗口最大值
//给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位
//。 
//
// 返回 滑动窗口中的最大值 。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
//输出：[3,3,5,5,6,7]
//解释：
//滑动窗口的位置                最大值
//---------------               -----
//[1  3  -1] -3  5  3  6  7       3
// 1 [3  -1  -3] 5  3  6  7       3
// 1  3 [-1  -3  5] 3  6  7       5
// 1  3  -1 [-3  5  3] 6  7       5
// 1  3  -1  -3 [5  3  6] 7       6
// 1  3  -1  -3  5 [3  6  7]      7
// 
//
// 示例 2： 
//
// 
//输入：nums = [1], k = 1
//输出：[1]
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// -10⁴ <= nums[i] <= 10⁴ 
// 1 <= k <= nums.length 
// 
//
// Related Topics 队列 数组 滑动窗口 单调队列 堆（优先队列） 区间最值查询 👍 3623 👎 0


import java.util.ArrayDeque;
import java.util.Deque;

public class P239SlidingWindowMaximum {

    public static void main(String[] args) {
        Solution solution = new P239SlidingWindowMaximum().new Solution();
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 暴力法-超时
         * <p>
         * 时间复杂度 O(n*k)
         * 空间复杂度 O(n)
         *
         * @param nums
         * @param k
         * @return
         */
        public int[] maxSlidingWindow(int[] nums, int k) {
            int[] ss = new int[nums.length - k + 1];

            for (int l = 0, r = 0; r < nums.length; r++) {
                while (l <= r && r - l + 1 == k) { // 只会执行一次
                    int max = Integer.MIN_VALUE;
                    for (int i = 0; i < k; i++) { // 超时的计算在这里
                        max = Math.max(nums[l + i], max);
                    }
                    ss[l] = max;
                    l++;
                }
            }
            return ss;
        }

        /**
         * 单调递减队列
         * <p>
         * 时间复杂度 O(n)
         * 空间复杂度 O(n)
         *
         * @param nums
         * @param k
         * @return
         */
        public int[] maxSlidingWindow2(int[] nums, int k) {
            int n = nums.length;
            int[] res = new int[n - k + 1];
            Deque<Integer> deque = new ArrayDeque<>(); // 存下标，对应值从队头到队尾严格递减
            for (int r = 0; r < nums.length; r++) {
                // 1. 维护单调性：弹掉队尾所有 <= nums[r] 的下标
                //    它们比新元素更老又更小，永远不可能再成为最大值
                while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[r]) {
                    deque.pollLast(); // 删除末尾
                }
                deque.offerLast(r); // 插入末尾
                // 2. 队头下标已滑出窗口左边界，弹掉
                // 检查头部是否过期
                if (deque.peekFirst() < r - k + 1) {
                    deque.pollFirst(); // 删除头部
                }
                // 3. 窗口形成后（r >= k-1），队头就是当前窗口最大值
                if (r >= k - 1) {
                    res[r - k + 1] = nums[deque.peekFirst()];
                }
            }
            return res;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}