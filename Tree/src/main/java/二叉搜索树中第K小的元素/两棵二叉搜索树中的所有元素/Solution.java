package 二叉搜索树中第K小的元素.两棵二叉搜索树中的所有元素;

import entity.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> res1 = new ArrayList<>();
        dfs(root1, res1);
        dfs(root2, res1);
        Collections.sort(res1);
       return res1;

    }

    private void dfs(TreeNode root1, ArrayList<Integer> res1) {
        if (root1 == null) {
            return;
        }
        dfs(root1.left, res1);
        res1.add(root1.val);
        dfs(root1.right, res1);
    }
}