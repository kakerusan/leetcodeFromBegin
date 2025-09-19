package 两两交换链表中的节点;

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
        ListNode listNode = new Solution().swapPairs(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4)))));
        while (listNode != null){
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
    }
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null){
            return head;
        }
        ListNode listNode = new ListNode(0);
        listNode.next = head;
        ListNode next = listNode;
       while (next.next != null && next.next.next != null){
           ListNode next1 = next.next;
           ListNode next2 = next1.next;

           next1.next = next2.next;
           next2.next = next1;
           next.next = next2;

           next = next1;
       }
        return listNode.next;
    }
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

}