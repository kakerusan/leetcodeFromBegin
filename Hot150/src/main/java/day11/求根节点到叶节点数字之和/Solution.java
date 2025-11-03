package day11.求根节点到叶节点数字之和;

import day10.TreeNode;

class Solution {
    public int sumNumbers(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return dfs(root, 0);
    }

    private int dfs(TreeNode root, int i) {
        if (root.left == null && root.right == null) {
            return i * 10 + root.val;
        }
        int left = 0;
        int right = 0;
        if (root.left != null) {
            left = dfs(root.left, i * 10 + root.val);
        }
        if (root.right != null) {
            right = dfs(root.right, i * 10 + root.val);
        }
        return left + right;

    }
}