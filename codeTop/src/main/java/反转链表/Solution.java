package 反转链表;

import java.util.List;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        if (head==null||head.next == null){
            return head;
        }
        ListNode dummy = new ListNode(-1);
        dummy.next=head;
        ListNode next = head.next;
        while (next!=null){
            head.next = next.next;
            next.next = dummy.next;
            dummy.next = next;
            next = head.next;
        }

        return dummy.next;


    }
}

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}