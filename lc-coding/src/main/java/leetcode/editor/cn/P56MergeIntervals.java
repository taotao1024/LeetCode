package leetcode.editor.cn;

// 合并区间
//以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返
//回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。 
//
// 
//
// 示例 1： 
//
// 
//输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
//输出：[[1,6],[8,10],[15,18]]
//解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
// 
//
// 示例 2： 
//
// 
//输入：intervals = [[1,4],[4,5]]
//输出：[[1,5]]
//解释：区间 [1,4] 和 [4,5] 可被视为重叠区间。 
//
// 示例 3： 
//
// 
//输入：intervals = [[4,7],[1,4]]
//输出：[[1,7]]
//解释：区间 [1,4] 和 [4,7] 可被视为重叠区间。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= intervals.length <= 10⁴ 
// intervals[i].length == 2 
// 0 <= starti <= endi <= 10⁴ 
// 
//
// Related Topics 数组 排序 快速排序 👍 2907 👎 0


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P56MergeIntervals {

    public static void main(String[] args) {
        Solution solution = new P56MergeIntervals().new Solution();
        check(solution,
                new int[][]{{1, 2}, {3, 4}},
                new int[][]{{1, 2}, {3, 4}});
        check(solution,
                new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}},
                new int[][]{{1, 6}, {8, 10}, {15, 18}});
        check(solution,
                new int[][]{{1, 4}, {4, 5}},
                new int[][]{{1, 5}});
        check(solution,
                new int[][]{{4, 7}, {1, 4}},
                new int[][]{{1, 7}});
        check(solution,
                new int[][]{{1, 3}},
                new int[][]{{1, 3}});
        check(solution,
                new int[][]{{1, 4}, {2, 3}},
                new int[][]{{1, 4}});
        check(solution,
                new int[][]{{1, 2}, {2, 3}, {3, 4}},
                new int[][]{{1, 4}});
        check(solution,
                new int[][]{{0, 0}},
                new int[][]{{0, 0}});
        // 零长度区间 [0,0] 与 [1,4] 相邻但不重叠，结果应保持两个区间
        check(solution,
                new int[][]{{1, 4}, {0, 0}},
                new int[][]{{0, 0}, {1, 4}});
        check(solution,
                new int[][]{{1, 3}, {1, 3}},
                new int[][]{{1, 3}});
        check(solution,
                new int[][]{{1, 10}, {2, 3}, {4, 5}},
                new int[][]{{1, 10}});

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] intervals, int[][] expected) {
        int[][] actual = solution.merge(intervals);
        if (!Arrays.deepEquals(actual, expected)) {
            throw new AssertionError("expected=" + Arrays.deepToString(expected)
                    + ", actual=" + Arrays.deepToString(actual)
                    + ", intervals=" + Arrays.deepToString(intervals));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 合并所有重叠区间。
         *
         * <p>思路：先按区间起点升序排序，再线性扫描。若下一个区间的起点小于等于
         * 当前区间的终点（闭区间端点相接也算重叠），则把当前区间终点扩展为两者较大值；
         * 否则当前区间已无法继续合并，将其加入结果并开启一个新区间。
         *
         * <p>这里用 {@code <=} 判断重叠，所以 [1,4] 与 [4,5] 会合并；
         * 而 [0,0] 与 [1,4] 因为 1 > 0，不会合并。
         *
         * <p>时间复杂度：O(n log n)（排序）；空间复杂度：O(n)（结果数组）。
         */
        public int[][] merge(int[][] intervals) {
            // 按起点升序排序，保证后续区间只可能向右扩展
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

            List<int[]> merged = new ArrayList<int[]>();
            // current 表示当前正在合并的区间；clone 避免修改输入数组
            int[] current = intervals[0].clone();
            for (int i = 1; i < intervals.length; i++) {
                // 起点 <= 当前终点：闭区间重叠（端点相接也算重叠）
                if (intervals[i][0] <= current[1]) {
                    // 取较大终点，覆盖被包含或向右延伸两种情况
                    current[1] = Math.max(current[1], intervals[i][1]);
                } else {
                    // 不再重叠：固化当前区间，并开启新区间
                    merged.add(current);
                    current = intervals[i].clone();
                }
            }
            // 最后一个区间尚未加入结果
            merged.add(current);
            return merged.toArray(new int[merged.size()][]);
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}