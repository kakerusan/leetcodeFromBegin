package day12.二叉搜索树的最小绝对差;

import day10.TreeNode;

import java.util.Stack;

class Solution {
    private int res = Integer.MAX_VALUE;
    private TreeNode pre = null;

    public int getMinimumDifference(TreeNode root) {
        if (root == null){
            return 0;
        }
        dfs(root);
        return res;
    }

    private void dfs(TreeNode root) {
        if (root == null){
            return;
        }
        dfs(root.left);
        if (pre != null){
            res = Math.min(res, root.val - pre.val);
        }
        pre = root;
        dfs(root.right);
    }
}
class Solution2 {

    public int getMinimumDifference(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        TreeNode pre = null;
        int res = Integer.MAX_VALUE;

        while (current != null || !stack.isEmpty()) {
            // 一直向左走到底，将路径上的节点入栈
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            // 弹出栈顶元素（当前最小未处理节点）
            current = stack.pop();

            // 处理当前节点
            if (pre != null) {
                res = Math.min(res, current.val - pre.val);
            }
            pre = current;

            // 转向右子树
            current = current.right;
        }

        return res;
    }

}