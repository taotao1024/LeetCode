package com.od.editor.od2026;

import java.util.Arrays;

/**
 * 订单配送路径规划。
 *
 * <p>问题：配送员从 (0,0) 出发，需要按顺序访问所有订单位置后回到 (0,0)。
 * 从一点到另一点只能上下左右移动，因此两点间最短耗时为曼哈顿距离。
 * 每个订单必须在 [startTime, endTime] 内到达，且不能提前到达后等待。
 * 出发时装载所有订单货物，若订单总重量超过 capacity，则任务无法执行。</p>
 *
 * <p>输出：满足所有约束时的最短总耗时；如果无法完成，返回 -1。</p>
 *
 * <p>算法：状态压缩动态规划。dp[mask][i] 表示已经访问 mask 中的订单，
 * 且当前停在订单 i 时的最早到达时间。初始化从起点直接前往每个订单，
 * 若到达时间不在该订单时间窗口内，则该状态不可达。
 * 转移时枚举下一个未访问订单 j，累加曼哈顿距离后检查 j 的时间窗口。
 * 最后枚举最后一个订单，计算其回到起点的时间并取最小值。</p>
 *
 * <p>复杂度：设订单数为 n。时间复杂度 O(2^n * n^2)，空间复杂度 O(2^n * n)。
 * 本算法适用于 n 较小的场景。</p>
 */
public class AC_1_订单配送路径规划 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, new Order[]{
                new Order(1, 0, 1, 1, 1),
                new Order(2, 0, 2, 2, 1)
        }, 2, 4L);

        check(solution, new Order[]{
                new Order(1, 0, 1, 10, 3),
                new Order(2, 0, 2, 10, 3)
        }, 5, -1L);

        check(solution, new Order[]{
                new Order(10, 0, 1, 5, 1)
        }, 10, -1L);

        check(solution, new Order[]{
                new Order(1, 0, 2, 2, 1)
        }, 1, -1L);

        check(solution, new Order[]{
                new Order(1, 0, 1, 1, 1),
                new Order(1, 1, 2, 10, 1)
        }, 2, 4L);

        check(solution, new Order[0], 0, 0L);
    }

    private static void check(Solution solution, Order[] orders, long capacity, long expected) {
        long actual = solution.minDeliveryTime(orders, capacity);
        if (actual != expected) {
            throw new AssertionError("capacity=" + capacity
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    public static class Order {
        private final int x;
        private final int y;
        private final long startTime;
        private final long endTime;
        private final long weight;

        public Order(int x, int y, long startTime, long endTime, long weight) {
            this.x = x;
            this.y = y;
            this.startTime = startTime;
            this.endTime = endTime;
            this.weight = weight;
        }
    }

    static class Solution {
        /**
         * 计算完成所有订单配送并回到起点的最短时间。
         *
         * @param orders   订单数组
         * @param capacity 车辆最大载重
         * @return 最短总耗时，无法完成时返回 -1
         */
        public long minDeliveryTime(Order[] orders, long capacity) {
            if (orders == null || orders.length == 0) {
                return 0L;
            }

            long totalWeight = 0L;
            for (Order order : orders) {
                totalWeight += order.weight;
            }
            if (totalWeight > capacity) {
                return -1L;
            }

            int n = orders.length;
            int full = (1 << n) - 1;
            long inf = Long.MAX_VALUE / 4;

            long[][] dp = new long[1 << n][n];
            for (long[] row : dp) {
                Arrays.fill(row, inf);
            }

            // 从起点直接前往每个订单
            for (int i = 0; i < n; i++) {
                long arrive = distanceFromOrigin(orders[i]);
                if (inWindow(orders[i], arrive)) {
                    dp[1 << i][i] = arrive;
                }
            }

            // 状态转移：从一个已访问订单前往下一个未访问订单
            for (int mask = 1; mask <= full; mask++) {
                for (int last = 0; last < n; last++) {
                    if ((mask & (1 << last)) == 0 || dp[mask][last] == inf) {
                        continue;
                    }

                    for (int next = 0; next < n; next++) {
                        if ((mask & (1 << next)) != 0) {
                            continue;
                        }

                        long arrive = dp[mask][last] + distance(orders[last], orders[next]);
                        if (!inWindow(orders[next], arrive)) {
                            continue;
                        }

                        int nextMask = mask | (1 << next);
                        dp[nextMask][next] = Math.min(dp[nextMask][next], arrive);
                    }
                }
            }

            long answer = inf;
            for (int last = 0; last < n; last++) {
                if (dp[full][last] == inf) {
                    continue;
                }

                long finish = dp[full][last] + distanceToOrigin(orders[last]);
                answer = Math.min(answer, finish);
            }

            return answer == inf ? -1L : answer;
        }

        private boolean inWindow(Order order, long arrive) {
            return order.startTime <= arrive && arrive <= order.endTime;
        }

        private long distanceFromOrigin(Order order) {
            return Math.abs((long) order.x) + Math.abs((long) order.y);
        }

        private long distanceToOrigin(Order order) {
            return distanceFromOrigin(order);
        }

        private long distance(Order a, Order b) {
            return Math.abs((long) a.x - b.x) + Math.abs((long) a.y - b.y);
        }
    }
}
