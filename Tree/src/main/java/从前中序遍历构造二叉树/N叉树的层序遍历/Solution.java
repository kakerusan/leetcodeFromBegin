package 从前中序遍历构造二叉树.N叉树的层序遍历;/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> levelOrder(Node root) {
        if (root == null) {
            return new ArrayList<>();
        }
        List<List<Integer>> res = new ArrayList<>();
        ArrayDeque<Node> treeNodes = new ArrayDeque<>();
        treeNodes.add(root);
        while (!treeNodes.isEmpty()) {
            ArrayList<Integer> temp = new ArrayList<>();
            int curSize = treeNodes.size();
            for (int i = curSize - 1; i >= 0; i--) {
                Node poll = treeNodes.poll();
                if (poll.children == null) {
                    continue;
                }
                temp.add(poll.val);
                treeNodes.addAll(poll.children);
            }
            res.add(temp);
        }
        return res;

    }

    static class Node {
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

}
