package 二叉树的遍历.二叉树的右视图;

import entity.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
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
    public static void main(String[] args) {
        Solution solution = new Solution();
        List<Integer> integers = solution.rightSideView(new TreeNode(1, new TreeNode(2), new TreeNode(3)));
        System.out.println(integers);
        List<Integer> integers1 = solution.rightSideView(new TreeNode(1, new TreeNode(2, new TreeNode(5), null), new TreeNode(3, null, new TreeNode(4))));
        System.out.println(integers1);
    }
    public List<Integer> rightSideView(TreeNode root) {
        ArrayDeque<TreeNode> deque = new ArrayDeque<>();
        if (root == null) {
            return new ArrayList<>();
        }
        ArrayList<Integer> res = new ArrayList<>();
        deque.push(root);
        while (!deque.isEmpty()) {
            int size = deque.size();
            for (int i = 0; i < size; i++) {
                TreeNode poll = deque.poll();
                if (i == size - 1) {
                    res.add(poll.val);
                }
                if (poll.left != null) {
                    deque.addLast(poll.left);
                }
                if (poll.right != null) {
                    deque.addLast(poll.right);
                }
            }
        }
        return res;


    }
}