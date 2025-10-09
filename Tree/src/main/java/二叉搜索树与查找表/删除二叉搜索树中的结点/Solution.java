package 二叉搜索树与查找表.删除二叉搜索树中的结点;

import entity.TreeNode;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }

        // 如果要删除的节点值小于当前节点值，在左子树中删除
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        // 如果要删除的节点值大于当前节点值，在右子树中删除
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }
        // 找到要删除的节点
        else {
            // 情况1：节点没有子节点（叶子节点）
            if (root.left == null && root.right == null) {
                return null;
            }
            // 情况2：节点只有右子节点
            else if (root.left == null) {
                return root.right;
            }
            // 情况3：节点只有左子节点
            else if (root.right == null) {
                return root.left;
            }
            // 情况4：节点有两个子节点
            else {
                // 找到右子树中的最小节点（中序后继）
                TreeNode minNode = findMin(root.right);
                // 用后继节点的值替换当前节点的值
                root.val = minNode.val;
                // 删除右子树中的后继节点
                root.right = deleteNode(root.right, minNode.val);
            }
        }

        return root;
    }

    // 找到以node为根的子树中的最小节点
    private TreeNode findMin(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
}
