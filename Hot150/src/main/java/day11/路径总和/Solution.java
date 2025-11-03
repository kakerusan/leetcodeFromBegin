package day11.路径总和;

import day10.TreeNode;

class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null){
            return false;
        }
        return dfs(root, targetSum);
    }

    private boolean dfs(TreeNode root, int targetSum) {
        if (root.left == null && root.right == null) {
            return root.val == targetSum;
        }
        boolean left = false;
        boolean right = false;
        if (root.left != null) {
            left = dfs(root.left, targetSum - root.val);
        }
        if (root.right != null) {
            right = dfs(root.right, targetSum - root.val);
        }
        return left || right;
    }
}