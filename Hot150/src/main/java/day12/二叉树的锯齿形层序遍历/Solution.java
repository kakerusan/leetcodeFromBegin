package day12.二叉树的锯齿形层序遍历;

import day10.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        List<List<Integer>> res = new ArrayList<>();
        ArrayDeque<TreeNode> treeNodeArrayDeque = new ArrayDeque<>();
        treeNodeArrayDeque.add(root);
        int level = 0;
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
            if (level % 2 == 1){
                list = new ArrayList<>(list);
                Collections.reverse( list);
                res.add(list);
            }else  {
                res.add(list);
            }

            level++;
        }
        return res;
    }
}