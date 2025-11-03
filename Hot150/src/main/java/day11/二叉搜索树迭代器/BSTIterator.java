package day11.二叉搜索树迭代器;

import day10.TreeNode;

import java.util.ArrayDeque;

class BSTIterator {
    private TreeNode cur;
    private final ArrayDeque<TreeNode> stack;

    public BSTIterator(TreeNode root) {
        stack = new ArrayDeque<>();
        // 初始化时只把最左边的一条链压入栈
        pushAllLeft(root);
    }

    public int next() {
        TreeNode node = stack.pop();
        // 如果有右子树，则处理其左子树
        if (node.right != null) {
            pushAllLeft(node.right);
        }
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushAllLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }
}

class BSTIterator2 {
    private TreeNode cur;
    private final ArrayDeque<TreeNode> stack;

    public BSTIterator2(TreeNode root) {
        stack = new ArrayDeque<>();
        // 初始化时只把最左边的一条链压入栈
        pushAllLeft(root);
    }

    public int next() {
        TreeNode node = stack.pop();
        // 如果有右子树，则处理其左子树
        if (node.right != null) {
            pushAllLeft(node.right);
        }
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushAllLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }
}


