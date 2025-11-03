package day12.二叉树的层平均值;

import day10.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        if (root == null){
            return new ArrayList<>();
        }
        List<Double> res = new ArrayList<>();
        ArrayDeque<TreeNode> treeNodeArrayDeque = new ArrayDeque<>();
        treeNodeArrayDeque.add( root);
        while (!treeNodeArrayDeque.isEmpty()){
            int size = treeNodeArrayDeque.size();
            double sum = 0;
            for (int i = 0; i < size; i++) {
                TreeNode poll = treeNodeArrayDeque.poll();
                sum += poll.val;
                if (poll.left != null){
                    treeNodeArrayDeque.add(poll.left);
                }
                if (poll.right != null){
                    treeNodeArrayDeque.add(poll.right);
                }
            }
            res.add(sum / size);
        }
        return res;
    }
}