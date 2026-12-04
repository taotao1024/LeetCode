package com.od.editor.od2026;

import java.util.Arrays;

/**
 * 寻找服务器组的最小差值下标。
 *
 * <p>问题：N 台服务器按编号顺序排列，nums[i] 表示第 i 台服务器的负载。
 * 选择一台服务器作为分界点，它左侧负载归 A 集群，右侧负载归 B 集群，
 * 分界点本身不计入任一集群。求使两个集群负载总量差值绝对值最小的分界点下标。
 * 若存在多个答案，返回最左侧的下标。</p>
 *
 * <p>约定：返回数组下标，从 0 开始。若平台要求服务器编号从 1 开始，将返回值加 1 即可。</p>
 *
 * <p>算法：前缀和 + 一次遍历。先求数组总和 total，再维护当前分界点左侧负载 left。
 * 分界点 i 的右侧负载为 total - left - nums[i]，两侧差值绝对值可 O(1) 求出。
 * 只有差值严格小于当前最小差值时才更新答案，相同差值保留更靠左的下标。
 * 差值不可能小于 0，因此首次遇到差值 0 可立即返回。</p>
 *
 * <p>复杂度：时间复杂度 O(n)，空间复杂度 O(1)。使用 long 计算负载和，避免溢出。</p>
 */
public class AC_1_寻找服务器组的最小差值下标 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, new int[]{1, 2, 3, 4, 3}, 3);
        check(solution, new int[]{1, 1, 1, 1}, 1);
        check(solution, new int[]{1, 2, 1}, 1);
        check(solution, new int[]{-1, 2, -3}, 0);
        check(solution, new int[]{5}, 0);
        check(solution, new int[]{0, 0, 0}, 0);
        check(solution, new int[]{10, 1, 1, 1, 10}, 2);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] nums, int expected) {
        int actual = solution.minDifferenceIndex1(nums);
        if (actual != expected) {
            throw new AssertionError("nums=" + Arrays.toString(nums)
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    static class Solution {
        /**
         * 返回使左右集群负载差值绝对值最小的分界点下标。
         *
         * @param nums 服务器负载数组
         * @return 最优分界点下标，从 0 开始
         */
        public int minDifferenceIndex(int[] nums) {
            if (nums == null || nums.length == 0) {
                return -1;
            }
            // 用于快速计算右侧的负载
            long total = 0L;
            for (int num : nums) {
                total += num;
            }

            long left = 0L;
            long minDiff = Long.MAX_VALUE;
            int answer = 0;

            for (int i = 0; i < nums.length; i++) {
                // 分界点 i 不计入任一侧，所以右侧负载需要减去 nums[i]
                long right = total - left - nums[i];
                long diff = left >= right ? left - right : right - left;

                // 只有严格更小时更新，保证差值相同返回最左侧下标
                if (diff < minDiff) {
                    minDiff = diff;
                    answer = i;
                }

                // 0 已经是可能的最小差值，直接返回当前最左侧最优下标
                if (diff == 0) {
                    return i;
                }

                left += nums[i];
            }

            return answer;
        }


        public int minDifferenceIndex1(int[] nums) {
            // 所有的负载和
            int sum = 0;
            for (int num : nums) {
                sum += num;
            }

            // 中间位置下标
            int rst = 0;
            // 左侧负载
            int left = 0;
            // 当前最小差值
            int minDiff = Integer.MAX_VALUE;
            for (int i = 0; i < nums.length; i++) {
                // 左侧负载
                int right = sum - nums[i] - left;
                int curDiff = (right > left) ? right - left : left - right;

                if (curDiff < minDiff) {
                    rst = i;
                    minDiff = curDiff;
                }
                // 0 已经是可能的最小差值
                if (minDiff == 0) {
                    return rst;
                }
                // 更新left
                // left追加，为下一轮比较做准备
                left += nums[i];
            }
            return rst;
        }
    }
}
