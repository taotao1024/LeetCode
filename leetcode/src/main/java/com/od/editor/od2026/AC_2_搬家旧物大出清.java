package com.od.editor.od2026;

import java.util.Arrays;

/**
 * 搬家旧物大出清。
 *
 * <p>问题：摊位上从左到右摆放 n 件旧物，第 i 件估值为 a[i]，可能为负。
 * 单件单卖出 1 件，成交额为它的估值；打包单卖出当前相邻的 2 件，成交额为两者中较大估值。
 * 每成一单收取固定服务费 c。剩余旧物会收拢，相邻关系会更新。
 * 求卖光全部旧物时的最大净收益（总成交额 - 总服务费）。</p>
 *
 * <p>算法：排序贪心。先假设全部单卖，净收益为 sum(a) - n * c。
 * 把两件旧物合并为一个打包单，相比两次单卖，少收入两者中较小的估值，但少交一次服务费，
 * 因此合并增量为 c - min(a[i], a[j])。最多只能合并 floor(n / 2) 次，
 * 所以将估值升序排序后，选择最小的至多 floor(n / 2) 件作为添头，
 * 仅当其估值小于 c 时累加正增益 c - a[i]。</p>
 *
 * <p>可行性：先单卖未参与打包的旧物，剩下的添头与较大物件数量相同；
 * 只要序列中同时存在两种角色，就一定存在相邻的一对，打包移除后继续即可。</p>
 *
 * <p>复杂度：时间复杂度 O(n log n)，空间复杂度 O(1)（不计输入数组副本）。
 * 净收益可能超过 32 位整数，使用 long 计算。</p>
 */
public class AC_2_搬家旧物大出清 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, new int[]{1, 2, 3}, 2, 1L);
        check(solution, new int[]{5, 1, 4, 2}, 3, 3L);
        check(solution, new int[]{-5, 1, 2}, 3, -3L);
        check(solution, new int[]{-5, -4, -3, -2}, 1, -7L);
        check(solution, new int[]{10}, 3, 7L);
        check(solution, new int[]{2, 100, 2}, 3, 96L);
        check(solution, new int[]{1, 2, 3, 4, 5}, 3, 3L);
        check(solution, new int[]{1_000_000_000, 1_000_000_000, 1_000_000_000}, 1, 2_999_999_997L);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] a, int c, long expected) {
        long actual = solution.maxNetProfit(a, c);
        if (actual != expected) {
            throw new AssertionError("a=" + Arrays.toString(a)
                    + ", c=" + c
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    static class Solution {
        /**
         * 计算卖光所有旧物后的最大净收益。
         *
         * @param a 旧物估值数组，可能为负
         * @param c 每单固定服务费
         * @return 最大净收益
         */
        public long maxNetProfit(int[] a, int c) {
            if (a == null || a.length == 0) {
                return 0L;
            }

            int[] sorted = a.clone();
            Arrays.sort(sorted);

            long ans = 0L;
            for (int value : sorted) {
                ans += value;
            }
            ans -= (long) sorted.length * c; // 单件卖完的价格

            int limit = sorted.length / 2;
            for (int i = 0; i < limit && (long) sorted[i] < c; i++) {
                ans += (long) c - sorted[i];
            }

            return ans;
        }
    }
}
