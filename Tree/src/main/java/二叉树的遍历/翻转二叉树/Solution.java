package 二叉树的遍历.翻转二叉树;

import entity.TreeNode;

import java.util.ArrayDeque;

class Solution {
    public TreeNode invertTree(TreeNode root) {

        if (root == null){
            return null;
        }
        ArrayDeque<TreeNode> queue  = new ArrayDeque<>();
        queue.push(root);
        while (!queue.isEmpty()){
            TreeNode pop = queue.pop();
            TreeNode temp = pop.left;
            pop.left = pop.right;
            pop.right = temp;
            if (pop.left != null){
                queue.push(pop.left);
            }
            if (pop.right != null){
                queue.push(pop.right);
            }
        }
        return root;
    }
}