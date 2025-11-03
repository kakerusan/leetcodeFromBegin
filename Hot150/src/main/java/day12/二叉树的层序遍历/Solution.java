package day12.二叉树的层序遍历;

import day10.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null){
            return new ArrayList<>();
        }
        List<List<Integer>> res = new ArrayList<>();
        ArrayDeque<TreeNode> treeNodeArrayDeque = new ArrayDeque<>();
        treeNodeArrayDeque.add(root);
        while (!treeNodeArrayDeque.isEmpty()){
            int size = treeNodeArrayDeque.size();
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = treeNodeArrayDeque.poll();
                list.add(node.val);
                if (node.left != null){
                    treeNodeArrayDeque.add(node.left);
                }
                if (node.right != null){
                    treeNodeArrayDeque.add(node.right);
                }
            }
            res.add(list);
        }
        return res;
        
    }
}