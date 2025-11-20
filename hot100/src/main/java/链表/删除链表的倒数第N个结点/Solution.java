package 链表.删除链表的倒数第N个结点;


import 链表.ListNode;

/**
 * Definition for singly-linked list.
 * public class entity.ListNode {
 *     int val;
 *     entity.ListNode next;
 *     entity.ListNode() {}
 *     entity.ListNode(int val) { this.val = val; }
 *     entity.ListNode(int val, entity.ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head==null){
            return head;
        }
        ListNode dummy =new ListNode(0);
        dummy.next=head;
        ListNode fast= dummy;
        ListNode slow =dummy;
        int len =-1;
        while (fast!=null) {
            len++;
            fast=fast.next;
        };
        for (int i = 0; i < len-n; i++) {
            slow=slow.next;
        }
        slow.next=slow.next.next;
        return dummy.next;





    }
}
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
