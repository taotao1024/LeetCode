package com.od.editor.od2026;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 矿区储量分析。
 * [二维数组入门](https://www.bilibili.com/video/BV1vVwYz6EHn/?spm_id_from=333.337.search-card.all.click&vd_source=e6ff14c454e378aba18508320c5b7a05)
 *
 * <p>问题：给定一个 M * N 的二维网格，0 表示该位置无矿区，正整数表示该位置的储量。
 * 上下左右四向连通的非零格子构成一个矿区，矿区总储量为连通区域内所有格子储量之和。
 * 求所有矿区总储量升序排序后的第 K 小值；若矿区数量不足 K，返回 -1。</p>
 *
 * <p>算法：连通块遍历与排序。逐格扫描网格，遇到未访问的正储量格子，就从该位置开始 BFS，
 * 遍历完整的四向连通区域。格子入队时立即标记已访问并累加储量，避免被不同邻居重复入队。
 * 每个连通区域得到一个总储量，全部收集后升序排序，取第 K 个。
 * 不同矿区即使储量相同也分别保留。</p>
 *
 * <p>核心不变量：每个正储量格子最多进入队列一次；一次 BFS 完整得到一个矿区；
 * visited 数组保证同一个格子不会属于两个矿区。</p>
 *
 * <p>复杂度：设网格大小为 M * N，矿区数为 cnt。遍历所有格子 O(M * N)，排序 O(cnt log cnt)，
 * 空间复杂度 O(M * N)，用于访问标记和 BFS 队列。</p>
 */
public class AC_1_矿区储量分析 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, new int[][]{
                {1, 2, 0},
                {0, 3, 0},
                {4, 0, 5}
        }, 2, 5L);

        check(solution, new int[][]{
                {1, 2, 0},
                {0, 3, 0},
                {4, 0, 5}
        }, 1, 4L);

        check(solution, new int[][]{
                {1, 2, 0},
                {0, 3, 0},
                {4, 0, 5}
        }, 4, -1L);

        check(solution, new int[][]{{7}}, 1, 7L);

        check(solution, new int[][]{
                {0, 0},
                {0, 0}
        }, 1, -1L);

        check(solution, new int[][]{
                {1, 0, 1},
                {0, 0, 0},
                {1, 0, 1}
        }, 3, 1L);

        check(solution, new int[][]{
                {1, 0},
                {0, 1}
        }, 2, 1L);

        check(solution, new int[][]{
                {1_000_000_000, 1_000_000_000},
                {1_000_000_000, 0}
        }, 1, 3_000_000_000L);
    }

    /**
     * 校验一组测试用例：比较算法返回值和预期值，不一致时立即抛出异常。
     */
    private static void check(Solution solution, int[][] grid, int k, long expected) {
        long actual = solution.kthMineReserve(grid, k);
        if (actual != expected) {
            throw new AssertionError("grid=" + Arrays.deepToString(grid)
                    + ", k=" + k
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    static class Solution {
        /**
         * 四向移动方向：下、上、右、左。
         * 题目只把上下左右视为相邻，不包含对角线。
         */
        private static final int[][] DIRS = {
                {1, 0}, // 下
                {-1, 0}, // 上
                {0, 1}, // 右
                {0, -1} // 左
        };

        /**
         * 返回第 K 小的矿区总储量。
         *
         * <p>过程：
         * 1. 校验输入并读取网格行列数；
         * 2. visited 记录格子是否已经属于某个矿区；
         * 3. 从左到右、从上到下扫描每个格子；
         * 4. 遇到未访问的正储量格子，用 BFS 找出完整连通块；
         * 5. 将该连通块总储量加入 reserves；
         * 6. 对 reserves 升序排序，返回第 K 个值。</p>
         *
         * @param grid 储量网格，0 表示无矿区，正数表示储量
         * @param k    查询排名，从 1 开始
         * @return 第 K 小矿区总储量；矿区不足 K 个时返回 -1
         */
        public long kthMineReserve(int[][] grid, int k) {
            // 非法输入直接返回 -1，避免访问空数组
            if (k <= 0 || grid == null || grid.length == 0
                    || grid[0] == null || grid[0].length == 0) {
                return -1L;
            }

            int m = grid.length;
            int n = grid[0].length;

            // visited[x][y] = true 表示该格子已经被某个矿区统计过 避免重复统计
            boolean[][] visited = new boolean[m][n];

            // reserves 保存每个矿区的总储量，相同储量也会分别加入
            List<Long> reserves = new ArrayList<>();

            // 扫描整个网格，每个未访问的正储量格子都是一个新矿区的起点
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] > 0 && !visited[i][j]) {
                        long total = bfs(grid, visited, i, j, m, n);
                        reserves.add(total);
                    }
                }
            }

            // 矿区数量不足 K 个，无法返回第 K 小
            if (k > reserves.size()) {
                return -1L;
            }

            // 升序排序后，第 K 小对应下标 k - 1
            reserves.sort(Long::compareTo);
            return reserves.get(k - 1);
        }

        /**
         * 从起点出发，用 BFS 遍历一个完整的四向连通矿区。
         *
         * <p>使用 long 累加储量，因为多个大整数储量相加可能超过 int 范围。
         * 入队时立即标记 visited，可以保证每个格子最多入队一次。</p>
         *
         * @param grid     储量网格
         * @param visited  访问标记数组
         * @param startX   起点行号
         * @param startY   起点列号
         * @param m        网格行数
         * @param n        网格列数
         * @return 当前连通矿区的总储量
         */
        private long bfs(int[][] grid, boolean[][] visited,
                         int startX, int startY, int m, int n) {
            long sum = 0L;
            ArrayDeque<int[]> queue = new ArrayDeque<>();

            // 起点立即标记并入队，避免后续从其他方向重复加入
            visited[startX][startY] = true;
            queue.offer(new int[]{startX, startY}); // 添加
            sum += grid[startX][startY];

            while (!queue.isEmpty()) {
                int[] cell = queue.poll();

                // 检查当前格子的上下左右四个邻居
                for (int[] dir : DIRS) {
                    int x = cell[0] + dir[0];
                    int y = cell[1] + dir[1];

                    // 越界位置跳过 x < 0 表示上边界越界  x >= m 表示下边界越界 y < 0 表示左边界越界 y >= n 表示右边界越界
                    if (x <= -1 || x >= m || y <= -1 || y >= n) {
                        continue;
                    }

                    // 已访问格子或空格子跳过
                    if (visited[x][y] || grid[x][y] <= 0) {
                        continue;
                    }

                    // 入队时立即标记并累加，避免同一格子被多个方向重复加入
                    visited[x][y] = true;
                    sum += grid[x][y];
                    queue.offer(new int[]{x, y});
                }
            }

            // BFS 结束时，sum 就是该连通区域的完整储量
            return sum;
        }
    }
}
