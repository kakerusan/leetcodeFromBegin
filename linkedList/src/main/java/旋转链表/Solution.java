package 旋转链表;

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
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode listNode = solution.rotateRight(head, 2);
        while (listNode != null) {
            System.out.print(listNode.val + " ");
            listNode = listNode.next;
        }
    }
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode node = head;
        int length = 0;
        while (node != null){
            length++;
            node = node.next;
        }
        k = k % length;
        if (k == 0){
            return head;
        }
        node = head;
        for (int i = 0; i < length - k -1; i++) {
            // 找到倒数第k个节点的前一个节点
            node = node.next;
        }
        ListNode tail = node;
        ListNode newHead = node.next;

        while (node.next != null){
           node= node.next;
        }
        tail.next = null;
        node.next = dummy.next;
        dummy.next = newHead;
        return dummy.next;



    }
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }









}