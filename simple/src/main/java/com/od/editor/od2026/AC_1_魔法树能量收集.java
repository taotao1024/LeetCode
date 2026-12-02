package com.od.editor.od2026;

import leetcode.editor.cn.Bean.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 魔法树路径和。
 * <p>
 * https://zhuanlan.zhihu.com/p/2109959250772489863
 * <p>问题：给定一棵按层序遍历序列化的二叉树，其中 "#" 表示空节点。
 * 找出所有从根节点到叶子节点的路径，使路径上的节点值之和等于目标能量值，
 * 按从左到右的深度优先顺序返回这些路径。</p>
 *
 * <p>算法：先按层序遍历数组还原二叉树，再从根节点进行 DFS。
 * DFS 过程中维护当前路径和剩余目标值，到达叶子节点时若剩余值为 0，
 * 则把当前路径加入结果。节点值可能为负数，因此不能按剩余值大小剪枝。</p>
 *
 * <p>复杂度：设节点数为 n。建树 O(n)，DFS O(n)，空间复杂度 O(n)。</p>
 */
public class AC_1_魔法树能量收集 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution,
                new String[]{"5", "4", "8", "11", "#", "13", "4", "7", "2", "#", "#", "5", "1"},
                22,
                expectedPaths(new int[]{5, 4, 11, 2}, new int[]{5, 8, 4, 5}));

        check(solution,
                new String[]{"5"},
                5,
                expectedPaths(new int[]{5}));

        check(solution,
                new String[]{"5"},
                4,
                expectedPaths());

        check(solution,
                new String[]{"5", "-2", "3"},
                3,
                expectedPaths(new int[]{5, -2}));

        check(solution,
                new String[]{"-1", "-2", "-3"},
                -4,
                expectedPaths(new int[]{-1, -3}));

        check(solution,
                new String[]{"1", "2", "3"},
                1,
                expectedPaths());

        check(solution,
                new String[]{"#"},
                0,
                expectedPaths());

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, String[] levelOrder, int target,
                              List<List<Integer>> expected) {
        List<List<Integer>> actual = solution.findEnergyPaths(levelOrder, target);
        if (!expected.equals(actual)) {
            throw new AssertionError("levelOrder=" + String.join(",", levelOrder)
                    + ", target=" + target
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    private static List<List<Integer>> expectedPaths(int[]... paths) {
        List<List<Integer>> res = new ArrayList<>();
        for (int[] path : paths) {
            List<Integer> list = new ArrayList<>();
            for (int value : path) {
                list.add(value);
            }
            res.add(list);
        }
        return res;
    }

    static class Solution {
        /**
         * 按层序遍历序列化数组建树，并返回所有路径和等于 target 的根到叶子路径。
         *
         * @param levelOrder 层序遍历数组，"#" 表示空节点
         * @param target     目标能量值
         * @return 所有满足条件的根到叶子路径
         */
        public List<List<Integer>> findEnergyPaths(String[] levelOrder, int target) {
            TreeNode root = buildTree(levelOrder);
            return pathSum(root, target);
        }

        /**
         * 返回二叉树中所有路径和等于 targetSum 的根到叶子路径。
         *
         * @param root      树根节点
         * @param targetSum 目标路径和
         * @return 满足条件的路径列表
         */
        public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
            List<List<Integer>> res = new ArrayList<>();
            dfs2(root, targetSum, new LinkedList<>(), res);
            return res;
        }

        private TreeNode buildTree(String[] levelOrder) {
            if (levelOrder == null || levelOrder.length == 0 || isNull(levelOrder[0])) {
                return null;
            }

            TreeNode root = new TreeNode(Integer.parseInt(levelOrder[0].trim()));
            Queue<TreeNode> queue = new ArrayDeque<>();
            queue.offer(root);

            int index = 1;
            while (!queue.isEmpty() && index < levelOrder.length) {
                TreeNode cur = queue.poll();

                if (!isNull(levelOrder[index])) {
                    cur.left = new TreeNode(Integer.parseInt(levelOrder[index].trim()));
                    queue.offer(cur.left);
                }
                index++;

                if (index < levelOrder.length && !isNull(levelOrder[index])) {
                    cur.right = new TreeNode(Integer.parseInt(levelOrder[index].trim()));
                    queue.offer(cur.right);
                }
                index++;
            }

            return root;
        }

        private boolean isNull(String token) {
            return token == null || "#".equals(token.trim());
        }

        private void dfs(TreeNode root, int remain, LinkedList<Integer> path, List<List<Integer>> res) {
            if (root == null) {
                return;
            }

            path.addLast(root.val);
            remain -= root.val;

            if (root.left == null && root.right == null) {
                if (remain == 0) {
                    res.add(new ArrayList<>(path));
                }
            } else {
                dfs(root.left, remain, path, res);
                dfs(root.right, remain, path, res);
            }

            path.removeLast();
        }

        private void dfs2(TreeNode tree, int remain, LinkedList<Integer> path, List<List<Integer>> res) {
            if (tree == null) {
                return;
            }

            path.addLast(tree.val);
            int i = remain - tree.val;

            if (tree.left == null && tree.right == null) {
                if (i == 0) {
                    res.add(new ArrayList<>(path));
                }
            }

            dfs2(tree.left, i, path, res);
            dfs2(tree.right, i, path, res);


            path.removeLast();
        }
    }
}
