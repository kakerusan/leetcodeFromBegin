package 反转链表;


/**
 * Definition for singly-linked list.
 * public class node.ListNode {
 *     int val;
 *     node.ListNode next;
 *     node.ListNode() {}
 *     node.ListNode(int val) { this.val = val; }
 *     node.ListNode(int val, node.ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

    
    public ListNode reverseList(ListNode head) {
        // 特判
        if (head == null || head.next == null) {
            return head;
        }

        ListNode preNode = null;
        ListNode curNode = head;
        while (curNode != null) {
            ListNode nextNode = curNode.next;
            curNode.next = preNode;
            preNode = curNode;
            curNode = nextNode;
        }
        return preNode;
    }


     public class ListNode {
         int val;
         ListNode next;
         ListNode() {}
         ListNode(int val) { this.val = val; }
         ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     }



}
