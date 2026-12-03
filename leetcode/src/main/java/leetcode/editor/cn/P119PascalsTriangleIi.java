package leetcode.editor.cn;

// 杨辉三角 II
//给定一个非负索引 rowIndex，返回「杨辉三角」的第 rowIndex 行。 
//
// 在「杨辉三角」中，每个数是它左上方和右上方的数的和。 
//
// 
//
// 
//
// 示例 1: 
//
// 
//输入: rowIndex = 3
//输出: [1,3,3,1]
// 
//
// 示例 2: 
//
// 
//输入: rowIndex = 0
//输出: [1]
// 
//
// 示例 3: 
//
// 
//输入: rowIndex = 1
//输出: [1,1]
// 
//
// 
//
// 提示: 
//
// 
// 0 <= rowIndex <= 33 
// 
//
// 
//
// 进阶： 
//
// 你可以优化你的算法到 O(rowIndex) 空间复杂度吗？ 
//
// Related Topics 数组 动态规划 👍 620 👎 0


import java.util.ArrayList;
import java.util.List;

public class P119PascalsTriangleIi {

    public static void main(String[] args) {
        Solution solution = new P119PascalsTriangleIi().new Solution();
        solution.getRow(3);
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public List<Integer> getRow(int rowIndex) {
            rowIndex = rowIndex + 1;
            ArrayList<ArrayList<Integer>> list = new ArrayList<ArrayList<Integer>>(rowIndex);
            for (int i = 0; i < rowIndex; i++) {
                ArrayList<Integer> item = new ArrayList<Integer>(i + 1);
                item.add(1);
                for (int j = 1; j < i; j++) {
                    item.add(list.get(i - 1).get(j - 1) + list.get(i - 1).get(j));
                }
                if (i > 0)
                    item.add(1);
                list.add(item);
            }
            return list.get(rowIndex - 1);
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}