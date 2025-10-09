package 二叉搜索树与查找表.二叉搜索树迭代器;

import entity.TreeNode;

import java.util.ArrayDeque;

class BSTIterator {
    private final ArrayDeque<TreeNode> stack;

    public BSTIterator(TreeNode root) {
        stack = new ArrayDeque<>();
        // 初始化时，将从根节点到最左节点的所有节点压入栈中
        pushAllLeftNodes(root);
    }

    public int next() {
        // 弹出栈顶节点，这就是下一个最小的节点
        TreeNode node = stack.pollLast();
        // 如果该节点有右子树，则将右子树中最左边的路径压入栈
        if (node.right != null) {
            pushAllLeftNodes(node.right);
        }
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    // 辅助方法：将从当前节点到最左节点的所有节点压入栈中
    private void pushAllLeftNodes(TreeNode node) {
        while (node != null) {
            stack.addLast(node);
            node = node.left;
        }
    }
}
