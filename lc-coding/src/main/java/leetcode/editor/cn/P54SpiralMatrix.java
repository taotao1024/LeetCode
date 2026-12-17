package leetcode.editor.cn;

// 螺旋矩阵
//给你一个 m 行 n 列的矩阵 matrix ，请按照 顺时针螺旋顺序 ，返回矩阵中的所有元素。 
//
// 
//
// 示例 1： 
// 
// 
//输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
//输出：[1,2,3,6,9,8,7,4,5]
// 
//
// 示例 2： 
// 
// 
//输入：matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
//输出：[1,2,3,4,8,12,11,10,9,5,6,7]
// 
//
// 
//
// 提示： 
//
// 
// m == matrix.length 
// n == matrix[i].length 
// 1 <= m, n <= 10 
// -100 <= matrix[i][j] <= 100 
// 
//
// Related Topics 数组 矩阵 模拟 👍 2218 👎 0


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P54SpiralMatrix {

    public static void main(String[] args) {
        Solution solution = new P54SpiralMatrix().new Solution();
        check(solution,
                new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                Arrays.asList(1, 2, 3, 6, 9, 8, 7, 4, 5));
        check(solution,
                new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}},
                Arrays.asList(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7));
        check(solution,
                new int[][]{{1}},
                Arrays.asList(1));
        check(solution,
                new int[][]{{1, 2, 3, 4}},
                Arrays.asList(1, 2, 3, 4));
        check(solution,
                new int[][]{{1}, {2}, {3}},
                Arrays.asList(1, 2, 3));
        check(solution,
                new int[][]{{1, 2}, {3, 4}},
                Arrays.asList(1, 2, 4, 3));
        check(solution,
                new int[][]{{1, 2, 3}, {4, 5, 6}},
                Arrays.asList(1, 2, 3, 6, 5, 4));
        check(solution,
                new int[][]{{1, 2}, {3, 4}, {5, 6}},
                Arrays.asList(1, 2, 4, 6, 5, 3));
        check(solution,
                new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}},
                Arrays.asList(1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5, 6, 7, 11, 10));
        check(solution,
                new int[][]{{-1, -2}, {-3, -4}},
                Arrays.asList(-1, -2, -4, -3));
        check(solution,
                new int[][]{{1, 2}},
                Arrays.asList(1, 2));
        check(solution,
                new int[][]{{1}, {2}},
                Arrays.asList(1, 2));

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] matrix, List<Integer> expected) {
        List<Integer> actual = solution.spiralOrder(matrix);
        if (!expected.equals(actual)) {
            throw new AssertionError("expected=" + expected + ", actual=" + actual);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度 O(m*n)
         * 空间复杂度 O(2*m*n) -> O(m*n)
         *
         * @param matrix
         * @return
         */
        public List<Integer> spiralOrder(int[][] matrix) {
            // 定义当前转向
            int index = 0;
            // 定义顺时针转向数组 右 下 左 上
            int[] x = new int[]{0, 1, 0, -1};
            int[] y = new int[]{1, 0, -1, 0};
            int yLen = matrix[0].length;
            int xLen = matrix.length;
            int curx = 0;
            int cury = 0;
            // flag 标记当前元素是否被访问过
            boolean[][] flag = new boolean[xLen][yLen]; // 空间复杂度 O(n*n)
            // 定义结果集合
            List<Integer> res = new ArrayList<>(); // 空间复杂度 O(n+n)

            while (res.size() < yLen * xLen) { // 时间复杂度 O(m*n)
                if (curx < 0 || curx >= xLen
                        || cury < 0 || cury >= yLen
                        || flag[curx][cury]) {
                    break;
                }

                // 添加当前元素
                res.add(matrix[curx][cury]);
                flag[curx][cury] = true;

                // 下一个元素
                int nextX = curx + x[index];
                int nextY = cury + y[index];

                // 判断是否越界、被访问
                if (nextX < 0 || nextX >= xLen
                        || nextY < 0 || nextY >= yLen
                        || flag[nextX][nextY]) {
                    // 转向
                    index = (index + 1) % 4;
                    curx += x[index];
                    cury += y[index];
                } else {
                    curx = nextX;
                    cury = nextY;
                }
            }
            return res;
        }

        public List<Integer> spiralOrder2(int[][] matrix) {
            List<Integer> ans = new ArrayList<>();
            int m = matrix.length, n = matrix[0].length;
            int left = 0, right = n - 1, top = 0, bottom = m - 1;
            while (left <= right && top <= bottom) {
                // 从左到右
                for (int i = left; i <= right; i++) {
                    ans.add(matrix[top][i]);
                }
                top++;
                // 从上到下
                for (int i = top; i <= bottom; i++) {
                    ans.add(matrix[i][right]);
                }
                right--;
                // 从右到左
                if (top <= bottom) {
                    for (int i = right; i >= left; i--) {
                        ans.add(matrix[bottom][i]);
                    }
                }
                bottom--;
                // 从下到上
                if (left <= right) {
                    for (int i = bottom; i >= top; i--) {
                        ans.add(matrix[i][left]);
                    }
                }
                left++;
            }
            return ans;
        }

//leetcode submit region end(Prohibit modification and deletion)

    }
}