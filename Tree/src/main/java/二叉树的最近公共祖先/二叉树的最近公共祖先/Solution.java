package 二叉树的最近公共祖先.二叉树的最近公共祖先;

import entity.TreeNode;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
      if (root == null || root == p || root == q){
          return root;
      }
      TreeNode left = lowestCommonAncestor(root.left, p, q);
      TreeNode right = lowestCommonAncestor(root.right, p, q);
      // 如果左右子树都返回了非空结果，则说明当前节点就是最近公共祖先
      if (left != null && right != null){
          return root;
      }
      return left == null ? right : left;

    }
}