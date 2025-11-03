package day10.对称二叉树;

import day10.TreeNode;

import java.util.ArrayDeque;

class Solution {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return dfs(root.left, root.right);
    }

    private boolean dfs(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }
        if (left == null || right == null || left.val != right.val) {
            return false;
        }
        return dfs(left.left, right.right) && dfs(left.right, right.left);
    }
}

class Solution2 {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        ArrayDeque<TreeNode> treeNodeArrayDeque = new ArrayDeque<>();
        treeNodeArrayDeque.add(root.left);
        treeNodeArrayDeque.add(root.right);
        while (!treeNodeArrayDeque.isEmpty()) {
            TreeNode left = treeNodeArrayDeque.poll();
            TreeNode right = treeNodeArrayDeque.poll();

            // 如果两个节点都为空，继续处理下一组
            if (left == null && right == null) {
                continue;
            }
            // 如果其中一个为空或者值不相等，返回false
            if (left == null || right == null || left.val != right.val) {
                return false;
            }
            // 将外侧和内侧的节点对加入队列
            treeNodeArrayDeque.add(left.left);
            treeNodeArrayDeque.add(right.right);
            treeNodeArrayDeque.add(left.right);
            treeNodeArrayDeque.add(right.left);


        }

        return true;


    }
}