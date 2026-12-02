package com.od.editor.od2024;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 第 k 大连续区间利润。
 *
 * <p>问题：给定整数数组 a，统计所有非空连续区间的利润和，按从大到小排序后返回第 k 个值。
 * 数值相同的利润不去重，不同起止位置对应的区间都单独占一个排名。</p>
 *
 * <p>算法：二重循环 + 滚动累加。固定左端点 l，令右端点 r 从 l 开始向右移动，
 * 每移动一次就执行 sum += a[r]，此时 sum 就是区间 [l, r] 的利润。
 * 枚举完所有区间后，将 n * (n + 1) / 2 个利润降序排序，返回下标 k - 1 的值。
 * 使用 long 保存累加结果，避免区间和超过 int 范围。</p>
 *
 * <p>复杂度：枚举区间 O(n^2)，排序 O(n^2 log n)，空间复杂度 O(n^2)。</p>
 */
public class KthLargestProfit {

    public static void main(String[] args) {
        Solution solution = new KthLargestProfit().new Solution();

        check(solution, new int[]{1, 2, 3}, 1, 6L);
        check(solution, new int[]{1, 2, 3}, 4, 3L);
        check(solution, new int[]{1, 2, 3}, 6, 1L);
        check(solution, new int[]{-1, -2, -3}, 1, -1L);
        check(solution, new int[]{-1, -2, -3}, 6, -6L);
        check(solution, new int[]{3, -1, 2}, 2, 3L);
        check(solution, new int[]{1, 1}, 2, 1L);
        check(solution, new int[]{1, 1}, 3, 1L);
        check(solution, new int[]{5}, 1, 5L);
        check(solution, new int[]{1_000_000_000, 1_000_000_000, 1_000_000_000}, 1, 3_000_000_000L);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] a, int k, long expected) {
        long actual = solution.kthLargestProfit(a, k);
        if (actual != expected) {
            throw new AssertionError("a=" + Arrays.toString(a)
                    + ", k=" + k
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    class Solution {
        public long kthLargestProfit(int[] a, int k) {
            int n = a.length;
            List<Long> sums = new ArrayList<>();

            for (int l = 0; l < n; l++) {
                long sum = 0;
                for (int r = l; r < n; r++) {
                    sum += a[r];
                    sums.add(sum);
                }
            }
            sums.sort(null);
            return sums.get(sums.size() - k);
        }
    }
}
