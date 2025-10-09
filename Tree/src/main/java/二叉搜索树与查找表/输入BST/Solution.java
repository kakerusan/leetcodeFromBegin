package 二叉搜索树与查找表.输入BST;

import entity.TreeNode;

import java.util.HashSet;
import java.util.Set;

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
    public boolean findTarget(TreeNode root, int k) {
        Set<Integer> seen = new HashSet<>();
        return findTargetHelper(root, k, seen);
    }

    private boolean findTargetHelper(TreeNode root, int k, Set<Integer> seen) {
        if (root == null) {
            return false;
        }

        // 检查是否存在配对的值
        if (seen.contains(k - root.val)) {
            return true;
        }

        // 将当前值加入集合
        seen.add(root.val);

        // 递归检查左右子树
        return findTargetHelper(root.left, k, seen) ||
                findTargetHelper(root.right, k, seen);
    }
}
