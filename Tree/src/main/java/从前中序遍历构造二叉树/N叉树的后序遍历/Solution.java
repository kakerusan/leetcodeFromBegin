package 从前中序遍历构造二叉树.N叉树的后序遍历;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

class Solution {
    /*
        public List<Integer> postorder(Node root) {
            LinkedList<Integer> res = new LinkedList<>();
            dfs(root, res);
            return res;
        }

        private void dfs(Node root, LinkedList<Integer> res) {
            if (root == null) {
                return;
            }
            for (Node node : root.children) {
                dfs(node, res);
            }
            res.add(root.val);
        }
    */
    public List<Integer> postorder(Node root) {
        // 处理边界情况
        if (root == null) {
            return new ArrayList<>();
        }

        // 存储结果，使用LinkedList可以在头部插入
        LinkedList<Integer> result = new LinkedList<>();
        // 使用栈存储待处理的节点
        Stack<Node> stack = new Stack<>();

        // 将根节点压入栈
        stack.push(root);

        // 迭代处理所有节点
        while (!stack.isEmpty()) {
            // 弹出栈顶节点
            Node node = stack.pop();
            // 在结果列表的头部插入当前节点值（实现逆序）
            result.addFirst(node.val);

            // 将当前节点的所有子节点压入栈中
            // 注意：按顺序压入，这样弹出时就是从左到右的顺序
            for (Node child : node.children) {
                if (child != null) {
                    stack.push(child);
                }
            }
        }

        return result;
    }
}


class Node {
    public int val;
    public List<Node> children;

    public Node() {
    }

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
}
