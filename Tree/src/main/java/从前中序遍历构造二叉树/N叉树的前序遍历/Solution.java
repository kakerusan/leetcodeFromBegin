package 从前中序遍历构造二叉树.N叉树的前序遍历;/*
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


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.preorder(new Node(1, new LinkedList<>()));
        List<Integer> preorder = solution.preorder(new Node(1, new LinkedList<>()));
        System.out.println(preorder);
    }
    /*public List<Integer> preorder(Node root) {
        if (root == null){
            return new LinkedList<>();
        }
        LinkedList<Integer> res = new LinkedList<>();
        ArrayDeque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()){
            int size = stack.size();
            for (int i = 0; i < size; i++) {
                Node node = stack.pop();
                res.add(node.val);
                for (int j = node.children.size() - 1; j >= 0; j--) {
                    stack.push(node.children.get(j));
                }
            }
        }
        return res;
    }*/
    public List<Integer> preorder(Node root) {
        List<Integer> res=new ArrayList<>();
        helper(root,res);
        return res;
    }
    public void helper(Node root,List<Integer> res){
        if(root==null){
            return;
        }
        res.add(root.val);
        for(Node ch:root.children){
            helper(ch,res);

        }
    }


    static class Node {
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
    }
}