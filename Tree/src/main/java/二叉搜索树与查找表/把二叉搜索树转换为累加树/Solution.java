package 二叉搜索树与查找表.把二叉搜索树转换为累加树;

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
    public TreeNode convertBST(TreeNode root) {
        if (root == null) {
            return null;
        }
        dfs(root, 0);
        return root;
    }

    private int dfs(TreeNode root, int i) {
        if (root == null) {
            return i;
        }
        root.val += dfs(root.right, i);
        return dfs(root.left, root.val);
    }
}