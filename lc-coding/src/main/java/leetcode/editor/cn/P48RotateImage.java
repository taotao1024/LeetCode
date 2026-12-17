package leetcode.editor.cn;

// 旋转图像
//给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。 
//
// 你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。 
//
// 
//
// 示例 1： 
// 
// 
//输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
//输出：[[7,4,1],[8,5,2],[9,6,3]]
// 
//
// 示例 2： 
// 
// 
//输入：matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
//输出：[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
// 
//
// 
//
// 提示： 
//
// 
// n == matrix.length == matrix[i].length 
// 1 <= n <= 20 
// -1000 <= matrix[i][j] <= 1000 
// 
//
// 
//
// Related Topics 数组 数学 矩阵 👍 2323 👎 0


import java.util.Arrays;

public class P48RotateImage {

    public static void main(String[] args) {
        Solution solution = new P48RotateImage().new Solution();
        check(solution,
                new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}});
        check(solution,
                new int[][]{{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}},
                new int[][]{{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}});
        check(solution,
                new int[][]{{1}},
                new int[][]{{1}});
        check(solution,
                new int[][]{{1, 2}, {3, 4}},
                new int[][]{{3, 1}, {4, 2}});
        check(solution,
                new int[][]{{-1, -2}, {-3, -4}},
                new int[][]{{-3, -1}, {-4, -2}});
        check(solution,
                new int[][]{{1, 1}, {1, 1}},
                new int[][]{{1, 1}, {1, 1}});
        check(solution,
                new int[][]{{5, 5, 5}, {5, 5, 5}, {5, 5, 5}},
                new int[][]{{5, 5, 5}, {5, 5, 5}, {5, 5, 5}});
        check(solution,
                new int[][]{{0, 1, 2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11}, {12, 13, 14, 15}},
                new int[][]{{12, 8, 4, 0}, {13, 9, 5, 1}, {14, 10, 6, 2}, {15, 11, 7, 3}});

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] matrix, int[][] expected) {
        int[][] a = copy(matrix);
        solution.rotate(a);
        assertMatrix(a, expected, "rotate", matrix);

        int[][] b = copy(matrix);
        solution.rotate2(b);
        assertMatrix(b, expected, "rotate2", matrix);

        int[][] c = copy(matrix);
        solution.rotate3(c);
        assertMatrix(c, expected, "rotate3", matrix);
    }

    private static int[][] copy(int[][] matrix) {
        int[][] copy = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            copy[i] = matrix[i].clone();
        }
        return copy;
    }

    private static void assertMatrix(int[][] actual, int[][] expected, String method, int[][] matrix) {
        if (!Arrays.deepEquals(actual, expected)) {
            throw new AssertionError(method + ": expected=" + Arrays.deepToString(expected)
                    + ", actual=" + Arrays.deepToString(actual)
                    + ", matrix=" + Arrays.deepToString(matrix));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 暴力破解
         * 时间复杂度：O(n^2)
         * 空间复杂度：O(n^2)
         *
         * @param matrix
         */
        public void rotate(int[][] matrix) {
            int x = matrix.length;
            int y = matrix[0].length;
            int[][] rst = new int[x][y];

            for (int i = 0; i < x; i++) {
                for (int j = 0; j < y; j++) {
                    rst[i][j] = matrix[x - 1 - j][i];
                }
            }
            for (int i = 0; i < x; i++) {
                System.arraycopy(rst[i], 0, matrix[i], 0, y);
            }
        }

        /**
         * 原地旋转
         * 时间复杂度：O(n^2)
         * 空间复杂度：O(1)
         *
         * @param matrix
         */
        public void rotate2(int[][] matrix) {
            int x = matrix.length;

            for (int i = 0; i < x / 2; i++) {
                for (int j = i; j < x - 1 - i; j++) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[x - 1 - j][i];
                    matrix[x - 1 - j][i] = matrix[x - 1 - i][x - 1 - j];
                    matrix[x - 1 - i][x - 1 - j] = matrix[x - 1 - (x - 1 - j)][x - 1 - i];
                    matrix[x - 1 - (x - 1 - j)][x - 1 - i] = temp;
                }
            }
        }

        /**
         * 上下翻转 + 左上右下对角线翻转
         * 时间复杂度：O(n^2)
         * 空间复杂度：O(1)
         *
         * @param matrix
         */
        public void rotate3(int[][] matrix) {
            int x = matrix.length;
            int y = matrix[0].length;

            for (int i = 0; i < x / 2; i++) { // 上下只遍历x的一半
                for (int j = 0; j < y; j++) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[x - 1 - i][j];
                    matrix[x - 1 - i][j] = temp;
                }
            }

            for (int i = 0; i < x; i++) {
                for (int j = 0; j < i; j++) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}