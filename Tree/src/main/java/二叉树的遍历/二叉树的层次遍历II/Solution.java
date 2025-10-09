package 二叉树的遍历.二叉树的层次遍历II;

import entity.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        /*List<List<Integer>> lists = solution.levelOrderBottom(new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7))));
        System.out.println(lists);
        System.out.println(solution.levelOrderBottom(new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)))));
*/        System.out.println(solution.levelOrderBottom(new TreeNode(1)));

    }
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) {
            return res;
        }

        Stack<List<Integer>> stack = new Stack<>();
        ArrayDeque<TreeNode> treeNodes = new ArrayDeque<>();
        treeNodes.add(root);
        while (!treeNodes.isEmpty()) {
            ArrayList<Integer> integers = new ArrayList<>();
            int curSize = treeNodes.size();
            for (int i = 0; i < curSize; i++) {
                TreeNode poll = treeNodes.poll();
                integers.add(poll.val);
                if (poll.left != null) {
                    treeNodes.add(poll.left);
                }
                if (poll.right != null) {
                    treeNodes.add(poll.right);
                }
            }
            stack.push(integers);
        }

        while (!stack.isEmpty()) {
            res.add(stack.pop());
        }
        return res;
    }

}