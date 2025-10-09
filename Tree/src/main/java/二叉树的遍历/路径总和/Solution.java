package 二叉树的遍历.路径总和;

import entity.TreeNode;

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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        return dfs(root, targetSum);
    }

    private boolean dfs(TreeNode root, int targetSum) {
        // 到达叶子节点，检查剩余目标值是否等于当前节点值
        if (root.left == null && root.right == null) {
            return root.val == targetSum;
        }
        // 递归检查左右子树
        boolean leftResult = false;
        boolean rightResult = false;
        if (root.left != null) {
            leftResult = dfs(root.left, targetSum - root.val);
        }
        if (root.right != null) {
            rightResult = dfs(root.right, targetSum - root.val);
        }
        return leftResult || rightResult;
    }
}