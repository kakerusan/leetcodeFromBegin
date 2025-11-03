package day9.随机链表的复制;

import java.util.HashMap;
import java.util.Objects;

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // 使用 HashMap 存储原节点和复制节点的映射关系
        HashMap<Node, Node> map = new HashMap<>();

        // 第一次遍历：复制所有节点，并建立原节点与新节点的映射关系
        Node cur = head;
        while (cur != null) {
            map.put(cur, new Node(cur.val));
            cur = cur.next;
        }

        // 第二次遍历：设置新节点的 next 和 random 指针
        cur = head;
        while (cur != null) {
            map.get(cur).next = map.get(cur.next);
            map.get(cur).random = map.get(cur.random);
            cur = cur.next;
        }

        // 返回复制链表的头节点
        return map.get(head);
    }
}

class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Node node = (Node) o;
        return val == node.val && Objects.equals(next, node.next) && Objects.equals(random, node.random);
    }

    @Override
    public int hashCode() {
        return Objects.hash(val, next, random);
    }
}