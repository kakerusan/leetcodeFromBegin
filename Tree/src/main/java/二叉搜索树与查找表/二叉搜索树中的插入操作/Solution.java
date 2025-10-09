package 二叉搜索树与查找表.二叉搜索树中的插入操作;

import entity.TreeNode;

class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {

        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        }
         else {
            root.right = insertIntoBST(root.right, val);
        }
         return root;
    }
}