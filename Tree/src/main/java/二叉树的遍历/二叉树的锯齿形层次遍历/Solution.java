package 二叉树的遍历.二叉树的锯齿形层次遍历;

import entity.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.zigzagLevelOrder(new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)))));
        System.out.println(solution.zigzagLevelOrder(new TreeNode(1)));
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null) {
            return List.of();
        }
        List<List<Integer>> res = new ArrayList<>();
        ArrayDeque<TreeNode> treeNodes = new ArrayDeque<>();
        treeNodes.add(root);
        int curLevel = 1;
        while (!treeNodes.isEmpty()) {
            ArrayDeque<Integer> curDeque = new ArrayDeque<>();
            int curSize = treeNodes.size();
            if (curLevel % 2 == 1) {
                for (int i = 0; i < curSize; i++) {
                    TreeNode poll = treeNodes.poll();
                    curDeque.addLast(poll.val);
                    if (poll.left != null) {
                        treeNodes.add(poll.left);
                    }
                    if (poll.right != null) {
                        treeNodes.add(poll.right);
                    }
                }
                res.add(new ArrayList<>(curDeque));
            } else {
                for (int i = 0; i < curSize; i++) {
                    TreeNode poll = treeNodes.poll();
                    curDeque.addFirst(poll.val);
                    if (poll.left != null) {
                        treeNodes.add(poll.left);
                    }
                    if (poll.right != null) {
                        treeNodes.add(poll.right);
                    }
                }
                res.add(new ArrayList<>(curDeque));
            }
            curLevel++;
        }
        return res;
    }
}