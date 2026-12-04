package leetcode.editor.cn;

// 平衡二叉树
//给定一个二叉树，判断它是否是 平衡二叉树 
//
// 
//
// 示例 1： 
// 
// 
//输入：root = [3,9,20,null,null,15,7]
//输出：true
// 
//
// 示例 2： 
// 
// 
//输入：root = [1,2,2,3,3,null,null,4,4]
//输出：false
// 
//
// 示例 3： 
//
// 
//输入：root = []
//输出：true
// 
//
// 
//
// 提示： 
//
// 
// 树中的节点数在范围 [0, 5000] 内 
// -10⁴ <= Node.val <= 10⁴ 
// 
//
// Related Topics 树 深度优先搜索 二叉树 👍 1735 👎 0


import leetcode.editor.cn.Bean.TreeNode;

public class P110BalancedBinaryTree {

    public static void main(String[] args) {
        Solution solution = new P110BalancedBinaryTree().new Solution();
    }

    //leetcode submit region begin(Prohibit modification and deletion)

    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     * int val;
     * TreeNode left;
     * TreeNode right;
     * TreeNode() {}
     * TreeNode(int val) { this.val = val; }
     * TreeNode(int val, TreeNode left, TreeNode right) {
     * this.val = val;
     * this.left = left;
     * this.right = right;
     * }
     * }
     */
    class Solution {
        public boolean isBalanced(TreeNode root) {
            if (null == root) {
                return true;
            }

            return Math.abs(dfs1(root.left, 1) - dfs1(root.right, 1)) <= 1 && isBalanced(root.left) && isBalanced(root.right);
        }

        int dfs1(TreeNode root, int i) {
            if (root == null)
                return i - 1;
            return Math.max(dfs1(root.right, i + 1), dfs1(root.left, i + 1));
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}