package leetcode.editor.cn;

// 搜索二维矩阵 II
//编写一个高效的算法来搜索 m x n 矩阵 matrix 中的一个目标值 target 。该矩阵具有以下特性： 
//
// 
// 每行的元素从左到右升序排列。 
// 每列的元素从上到下升序排列。 
// 
//
// 
//
// 示例 1： 
// 
// 
//输入：matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21
//,23,26,30]], target = 5
//输出：true
// 
//
// 示例 2： 
// 
// 
//输入：matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21
//,23,26,30]], target = 20
//输出：false
// 
//
// 
//
// 提示： 
//
// 
// m == matrix.length 
// n == matrix[i].length 
// 1 <= n, m <= 300 
// -10⁹ <= matrix[i][j] <= 10⁹ 
// 每行的所有元素从左到右升序排列 
// 每列的所有元素从上到下升序排列 
// -10⁹ <= target <= 10⁹ 
// 
//
// Related Topics 数组 二分查找 分治 矩阵 👍 1889 👎 0


public class P240SearchA2dMatrixIi {

    public static void main(String[] args) {
        Solution solution = new P240SearchA2dMatrixIi().new Solution();
        int[][] matrix = {
                {1, 4, 7, 11, 15},
                {2, 5, 8, 12, 19},
                {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24},
                {18, 21, 23, 26, 30}
        };
        check(solution, matrix, 5, true);
        check(solution, matrix, 20, false);
        check(solution, matrix, 1, true);
        check(solution, matrix, 30, true);
        check(solution, matrix, -1, false);
        check(solution, matrix, 31, false);
        check(solution, matrix, 15, true);
        check(solution, matrix, 18, true);
        check(solution, matrix, 8, true);
        check(solution, matrix, 0, false);

        check(solution, new int[][]{{1}}, 1, true);
        check(solution, new int[][]{{1}}, 2, false);
        check(solution, new int[][]{{1, 3, 5}}, 3, true);
        check(solution, new int[][]{{1, 3, 5}}, 4, false);
        check(solution, new int[][]{{1}, {3}, {5}}, 5, true);
        check(solution, new int[][]{{1}, {3}, {5}}, 4, false);
        check(solution, new int[][]{{-5, -3, -1}, {-2, 0, 2}, {3, 5, 7}}, 0, true);
        check(solution, new int[][]{{-5, -3, -1}, {-2, 0, 2}, {3, 5, 7}}, 4, false);
        check(solution, new int[][]{{-5, -3, -1}, {-2, 0, 2}, {3, 5, 7}}, -5, true);
        check(solution, new int[][]{{1, 2, 2}, {2, 3, 4}, {3, 4, 5}}, 2, true);
        check(solution, new int[][]{{1, 2, 2}, {2, 3, 4}, {3, 4, 5}}, 6, false);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] matrix, int target, boolean expected) {
        boolean actual = solution.searchMatrix2(matrix, target);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected + ", actual=" + actual
                    + ", target=" + target);
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 暴力破解：遍历矩阵中的每个元素
         * 时间复杂度：O(m*n)
         * 空间复杂度：O(1)
         *
         * @param matrix
         * @param target
         * @return
         */
        public boolean searchMatrix(int[][] matrix, int target) {
            for (int[] row : matrix) {
                for (int element : row) {
                    if (element == target) {
                        return true;
                    }
                }
            }
            return false;
        }

        /**
         * 二分查找：对每一行有序数组做二分
         * 时间复杂度：O(m*log n)
         * 空间复杂度：O(1)
         *
         * @param matrix
         * @param target
         * @return
         */
        public boolean searchMatrix2(int[][] matrix, int target) {
            for (int[] row : matrix) {
                int index = search(row, target);
                if (index >= 0) {
                    return true;
                }
            }
            return false;
        }

        /**
         * 在有序数组中二分查找目标值
         * 时间复杂度：O(log n)
         * 空间复杂度：O(1)
         *
         * @param nums
         * @param target
         * @return 找到返回下标，否则返回 -1
         */
        public int search(int[] nums, int target) {
            int l = -1, r = nums.length;
            while (l + 1 != r) {
                int mid = (r + l) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] <= target) {
                    l = mid;
                } else {
                    r = mid;
                }
            }
            return -1;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}