package 二叉搜索树中第K小的元素.修剪二叉搜索树;

import entity.TreeNode;

class Solution {
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null){
            return null;
        }
        root =dfs(root, low, high);
        return root;
    }

    private TreeNode dfs(TreeNode root, int low, int high) {
        if (root == null){
            return null;
        }
        if (root.val < low){
            return dfs(root.right, low, high);
        }
        if (root.val > high){
            return dfs(root.left, low, high);
        }
        root.left = dfs(root.left, low, high);
        root.right = dfs(root.right, low, high);
        return root;
    }
}