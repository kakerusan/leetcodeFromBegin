package day12.二叉搜索树中第K小的元素;

import day10.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> res = new ArrayList<>();
        if (root == null){
            return -1;
        }
        ArrayDeque<TreeNode> treeNodeArrayDeque = new ArrayDeque<>();
        TreeNode current = root ;
        while (!treeNodeArrayDeque.isEmpty()||current!=null){

            while (current != null){
                treeNodeArrayDeque.push(current);
                current = current.left;
            }
            current = treeNodeArrayDeque.pop();
            res.add(current.val);
            k--;
            if (k==0) {
                return res.getLast();
            }
            current = current.right;
        }
        return res.getLast();
    }
}