package 二叉树的遍历.完全二叉树的节点个数;

import entity.TreeNode;

class Solution {
    public int countNodes(TreeNode root) {
        return root==null?0:1+countNodes(root.left)+countNodes(root.right);
    }
}