package leetcode.editor.cn;

// 岛屿数量
//给你一个由 '1'（陆地）和 '0'（水）组成的的二维网格，请你计算网格中岛屿的数量。 
//
// 岛屿总是被水包围，并且每座岛屿只能由水平方向和/或竖直方向上相邻的陆地连接形成。 
//
// 此外，你可以假设该网格的四条边均被水包围。 
//
// 
//
// 示例 1： 
//
// 
//输入：grid = [
//  ['1','1','1','1','0'],
//  ['1','1','0','1','0'],
//  ['1','1','0','0','0'],
//  ['0','0','0','0','0']
//]
//输出：1
// 
//
// 示例 2： 
//
// 
//输入：grid = [
//  ['1','1','0','0','0'],
//  ['1','1','0','0','0'],
//  ['0','0','1','0','0'],
//  ['0','0','0','1','1']
//]
//输出：3
// 
//
// 
//
// 提示： 
//
// 
// m == grid.length 
// n == grid[i].length 
// 1 <= m, n <= 300 
// grid[i][j] 的值为 '0' 或 '1' 
// 
//
// Related Topics 深度优先搜索 广度优先搜索 并查集 数组 矩阵 👍 3074 👎 0


import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class P200NumberOfIslands {

    public static void main(String[] args) {
        Solution solution = new P200NumberOfIslands().new Solution();
        // 官方示例 1：连成一片的陆地
        check(solution, new char[][]{
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        }, 1);
        // 官方示例 2：三座互不相连的岛屿
        check(solution, new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        }, 3);
        // 空网格
        check(solution, null, 0);
        check(solution, new char[0][0], 0);
        // 单元素：水 / 陆地
        check(solution, new char[][]{{'0'}}, 0);
        check(solution, new char[][]{{'1'}}, 1);
        // 单行 / 单列
        check(solution, new char[][]{{'1', '0', '1', '0', '1'}}, 3);
        check(solution, new char[][]{{'1'}, {'0'}, {'1'}}, 2);
        // 全水 / 全陆
        check(solution, new char[][]{{'0', '0', '0'}, {'0', '0', '0'}}, 0);
        check(solution, new char[][]{{'1', '1', '1'}, {'1', '1', '1'}}, 1);
        // 仅对角相邻不算连通
        check(solution, new char[][]{{'1', '0'}, {'0', '1'}}, 2);
        check(solution, new char[][]{{'1', '0', '1'}, {'0', '1', '0'}, {'1', '0', '1'}}, 5);

        System.out.println("所有测试通过");
    }

    /**
     * 同时校验 DFS 和 BFS 两种实现。
     * 两种算法都会把访问过的陆地原地改成 '0'，所以每次都传入独立副本。
     */
    private static void check(Solution solution, char[][] grid, int expected) {
        int actualDfs = solution.numIslands(copy(grid));
        int actualBfs = solution.numIslands2(copy(grid));
        if (actualDfs != expected || actualBfs != expected) {
            throw new AssertionError("expected=" + expected
                    + ", numIslands=" + actualDfs
                    + ", numIslands2=" + actualBfs
                    + ", grid=" + Arrays.deepToString(grid));
        }
    }

    /**
     * 深拷贝二维网格，避免不同实现之间共享并修改同一份数据。
     */
    private static char[][] copy(char[][] grid) {
        if (grid == null) {
            return null;
        }
        char[][] copy = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        return copy;
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {


        /**
         * 深度优先搜索
         * 时间复杂度 O(MN)
         * 空间复杂度 O(MN)
         *
         * @param grid
         * @return
         */
        public int numIslands(char[][] grid) {
            if (grid == null || grid.length == 0) {
                return 0;
            }

            int nr = grid.length;
            int nc = grid[0].length;
            int num_islands = 0;
            for (int r = 0; r < nr; ++r) {
                for (int c = 0; c < nc; ++c) {
                    if (grid[r][c] == '1') {
                        ++num_islands;
                        dfs(grid, r, c);
                    }
                }
            }

            return num_islands;
        }

        void dfs(char[][] grid, int r, int c) {
            int nr = grid.length;
            int nc = grid[0].length;

            if (r < 0 || c < 0 || r >= nr || c >= nc || grid[r][c] == '0') {
                return;
            }

            grid[r][c] = '0';
            dfs(grid, r - 1, c);
            dfs(grid, r + 1, c);
            dfs(grid, r, c - 1);
            dfs(grid, r, c + 1);
        }

        /**
         * 广度优先搜索
         * 时间复杂度 O(MN)
         * 空间复杂度 O(MN)
         *
         * @param grid
         * @return
         */
        public int numIslands2(char[][] grid) {
            if (grid == null || grid.length == 0) {
                return 0;
            }

            int nr = grid.length;
            int nc = grid[0].length;
            int num_islands = 0;

            for (int r = 0; r < nr; ++r) {
                for (int c = 0; c < nc; ++c) {
                    if (grid[r][c] == '1') {
                        ++num_islands;
                        grid[r][c] = '0';
                        Queue<Integer> neighbors = new LinkedList<>();
                        neighbors.add(r * nc + c);
                        while (!neighbors.isEmpty()) {
                            int id = neighbors.remove();
                            int row = id / nc;
                            int col = id % nc;
                            if (row - 1 >= 0 && grid[row - 1][col] == '1') {
                                neighbors.add((row - 1) * nc + col);
                                grid[row - 1][col] = '0';
                            }
                            if (row + 1 < nr && grid[row + 1][col] == '1') {
                                neighbors.add((row + 1) * nc + col);
                                grid[row + 1][col] = '0';
                            }
                            if (col - 1 >= 0 && grid[row][col - 1] == '1') {
                                neighbors.add(row * nc + col - 1);
                                grid[row][col - 1] = '0';
                            }
                            if (col + 1 < nc && grid[row][col + 1] == '1') {
                                neighbors.add(row * nc + col + 1);
                                grid[row][col + 1] = '0';
                            }
                        }
                    }
                }
            }

            return num_islands;
        }

    }
//leetcode submit region end(Prohibit modification and deletion)

}