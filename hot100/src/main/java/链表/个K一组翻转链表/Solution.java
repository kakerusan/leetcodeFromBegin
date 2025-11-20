package 链表.个K一组翻转链表;

import 链表.ListNode;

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
    public static void main(String[] args) {
        ListNode listNode = new Solution().reverseKGroup(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))), 2);
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (k == 1) return head;
        ListNode dummy = new ListNode(-1);
        ListNode pre = dummy;
        ListNode fast = dummy;
        dummy.next = head;
        while (true) {
            for (int i = 0; i < k; i++) {
                fast = fast.next;
                if (fast == null) {
                    return dummy.next;
                }
            }
            fast = pre.next;
            reverseLinkedlist(pre, k);
            pre = fast;
        }

    }

    private void reverseLinkedlist(ListNode pre, int k) {
        if (pre == null) return;
        ListNode next = pre.next;
        for (int i = 0; i < k-1; i++) {
            ListNode next1 = next.next;
            next.next = next1.next;
            next1.next = pre.next;
            pre.next = next1;
        }
    }
}