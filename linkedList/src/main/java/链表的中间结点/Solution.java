package 链表的中间结点;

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
    public ListNode middleNode(ListNode head) {
        ListNode first = new ListNode();
        ListNode second = new ListNode(-1);
        first.next = head;
        second.next = head;
        while (first != null && first.next != null) {
            first = first.next.next;
            second = second.next;
        }
        if (first == null){
            return second;
        }else {
            return second.next;
        }

    }
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}