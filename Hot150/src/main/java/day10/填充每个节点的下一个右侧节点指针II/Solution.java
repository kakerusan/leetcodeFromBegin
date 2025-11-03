package day10.填充每个节点的下一个右侧节点指针II;

import java.util.ArrayDeque;

class Solution {
    public Node connect(Node root) {
        if(root==null){
            return null;
        }
        ArrayDeque<Node> nodeArrayDeque = new ArrayDeque<>();
        nodeArrayDeque.add(root);
        while(!nodeArrayDeque.isEmpty()){
            int size = nodeArrayDeque.size();
            for(int i=0;i<size;i++){
                Node node = nodeArrayDeque.poll();
                if (node== null){
                    continue;
                }
                node.next = i==size-1?null:nodeArrayDeque.peek();
                if (node.left != null)
                    nodeArrayDeque.add(node.left);
                if (node.right != null)
                    nodeArrayDeque.add(node.right);

            }

        }
        return root;
    }
}
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
}