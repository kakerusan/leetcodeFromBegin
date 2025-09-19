package 两数相加II;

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
        ListNode listNode2 = solution.addTwoNumbers(new ListNode(7, new ListNode(2, new ListNode(4, new ListNode(3)))), new ListNode(5, new ListNode(6, new ListNode(4))));
        while (listNode2 != null) {
            System.out.print(listNode2.val + "  ");
            listNode2 = listNode2.next;
        }
        System.out.println();
        ListNode listNode1 = solution.addTwoNumbers(new ListNode(5), new ListNode(5));
        while (listNode1 != null) {
            System.out.print(listNode1.val+"  ");
            listNode1 = listNode1.next;
        }
        System.out.println();
        ListNode listNode = solution.addTwoNumbers(new ListNode(9, new ListNode(9, new ListNode(9))), new ListNode(9, new ListNode(9)));
        while (listNode != null){
            System.out.print(listNode.val+"  ");
            listNode = listNode.next;
        }
        System.out.println();
            }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ArrayDeque<Integer> l1Stack = new ArrayDeque<>();
        ArrayDeque<Integer> l2Stack = new ArrayDeque<>();
        while (l1 != null) {
            l1Stack.push(l1.val);
            l1 = l1.next;
        }
        while (l2 != null){
            l2Stack.push(l2.val);
            l2 = l2.next;
        }
        ListNode dummy = new ListNode(-1);
        ListNode head = null;

        int carry = 0;
        while (!l1Stack.isEmpty() || !l2Stack.isEmpty() || carry != 0) {
            int a = l1Stack.isEmpty() ? 0 : l1Stack.pop();
            int b = l2Stack.isEmpty() ? 0 : l2Stack.pop();
            int sum = a + b + carry;
            carry = sum / 10;
            head = new ListNode(sum % 10, head);
        }
        return head;
    }
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}