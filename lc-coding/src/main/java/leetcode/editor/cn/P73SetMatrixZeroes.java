package leetcode.editor.cn;

// 矩阵置零
//给定一个 m x n 的矩阵，如果一个元素为 0 ，则将其所在行和列的所有元素都设为 0 。请使用 原地 算法。 
//
// 
// 
//
// 
//
// 示例 1： 
// 
// 
//输入：matrix = [[1,1,1],[1,0,1],[1,1,1]]
//输出：[[1,0,1],[0,0,0],[1,0,1]]
// 
//
// 示例 2： 
// 
// 
//输入：matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
//输出：[[0,0,0,0],[0,4,5,0],[0,3,1,0]]
// 
//
// 
//
// 提示： 
//
// 
// m == matrix.length 
// n == matrix[0].length 
// 1 <= m, n <= 200 
// -2³¹ <= matrix[i][j] <= 2³¹ - 1 
// 
//
// 
//
// 进阶： 
//
// 
// 一个直观的解决方案是使用 O(mn) 的额外空间，但这并不是一个好的解决方案。 
// 一个简单的改进方案是使用 O(m + n) 的额外空间，但这仍然不是最好的解决方案。 
// 你能想出一个仅使用常量空间的解决方案吗？ 
// 
//
// Related Topics 数组 哈希表 矩阵 👍 1435 👎 0


import java.util.Arrays;

public class P73SetMatrixZeroes {

    public static void main(String[] args) {
        Solution solution = new P73SetMatrixZeroes().new Solution();
        check(solution,
                new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}},
                new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}});
        check(solution,
                new int[][]{{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}},
                new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}});
        check(solution,
                new int[][]{{1, 2}, {3, 4}},
                new int[][]{{1, 2}, {3, 4}});
        check(solution,
                new int[][]{{0}},
                new int[][]{{0}});
        check(solution,
                new int[][]{{5}},
                new int[][]{{5}});
        check(solution,
                new int[][]{{1, 0, 3}},
                new int[][]{{0, 0, 0}});
        check(solution,
                new int[][]{{1}, {0}, {3}},
                new int[][]{{0}, {0}, {0}});
        check(solution,
                new int[][]{{0, 0}, {0, 0}},
                new int[][]{{0, 0}, {0, 0}});
        check(solution,
                new int[][]{{1, 0, 2, 0}, {3, 4, 5, 6}},
                new int[][]{{0, 0, 0, 0}, {3, 0, 5, 0}});
        check(solution,
                new int[][]{{1, 2, 3}, {0, 4, 5}, {0, 6, 7}},
                new int[][]{{0, 2, 3}, {0, 0, 0}, {0, 0, 0}});
        check(solution,
                new int[][]{{0, 1, 2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11}},
                new int[][]{{0, 0, 0, 0}, {0, 5, 6, 7}, {0, 9, 10, 11}});
        check(solution,
                new int[][]{{-1, 0, 3}, {4, -5, 6}},
                new int[][]{{0, 0, 0}, {4, 0, 6}});
        check(solution,
                new int[][]{{1, 0, 3}, {0, 5, 6}, {7, 8, 9}},
                new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 9}});

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] matrix, int[][] expected) {
        solution.setZeroes(matrix);
        if (!Arrays.deepEquals(matrix, expected)) {
            throw new AssertionError("expected=" + Arrays.deepToString(expected)
                    + ", actual=" + Arrays.deepToString(matrix));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度：O(2*m*n(m+n)) -> O(mn(m+n)
         * 空间复杂度：O(m*n)
         *
         * @param matrix
         */
        public void setZeroes(int[][] matrix) {
            int x = matrix.length;
            int y = matrix[0].length;
            boolean[][] flag = new boolean[x][y];


            // flag 初始化
            for (int i = 0; i < x; i++) {
                for (int j = 0; j < y; j++) {
                    if (matrix[i][j] == 0) {
                        // flag 记录哪些位置需要置零
                        setZeroes(flag, i, j);
                    }
                }
            }
            // matrix 置零
            for (int i = 0; i < x; i++) {
                for (int j = 0; j < y; j++) {
                    if (flag[i][j]) {
                        matrix[i][j] = 0;
                    }
                }
            }

        }

        /**
         * 时间复杂度 O(m+n)
         * 空间复杂度 O(1)
         *
         * @param flge
         * @param i
         * @param j
         */
        void setZeroes(boolean[][] flge, int i, int j) {
            // i 行置零
            for (int k = 0; k < flge[0].length; k++) {
                flge[i][k] = true;
            }
            // j 列清零
            for (int k = 0; k < flge.length; k++) {
                flge[k][j] = true;
            }
        }


    }
//leetcode submit region end(Prohibit modification and deletion)

}