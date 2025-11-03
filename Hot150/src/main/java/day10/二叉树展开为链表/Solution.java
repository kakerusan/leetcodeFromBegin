package day10.二叉树展开为链表;

import day10.TreeNode;

import java.util.ArrayDeque;
class Solution {
    public void flatten(TreeNode root) {
        if (root == null) return;

        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();

            // 先压入右子树，再压入左子树（保证左子树先处理）
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }

            // 将当前节点的右指针指向栈顶元素（即下一个应该访问的节点）
            if (!stack.isEmpty()) {
                current.right = stack.peek();
            }
            // 左指针置空
            current.left = null;
        }
    }
}
