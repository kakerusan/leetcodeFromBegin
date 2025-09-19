package 重排链表;

import java.util.ArrayDeque;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4))));
        solution.reorderList(head);
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
        ListNode head1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        solution.reorderList(head1);
        while (head1 != null) {
            System.out.print(head1.val + " ");
            head1 = head1.next;
        }
    }
    public void reorderList(ListNode head) {
        int length = 0;
       ListNode node = head;
        ArrayDeque<ListNode> nodesStack = new ArrayDeque<>();
        while (node != null){
            nodesStack.push(node);
            length++;
            node = node.next;
        }
        node = head;
        for (int i = 0; i < length / 2 ; i++) {
            ListNode pop = nodesStack.pop();
            ListNode next = node.next;

            node.next = pop;
            pop.next = next;
            node = next;
        }
        node.next = null;

    }
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}