package day9.删除链表的倒数第N个结点;

import day9.ListNode;

class Solution {
    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        Solution solution = new Solution();
        ListNode x = solution.removeNthFromEnd(head, 2);
        while (x != null) {
            System.out.print(x.val + " ");
            x = x.next;
        }
        System.out.println();
        System.out.println(new Solution().removeNthFromEnd(new ListNode(1), 1));
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return null;
        }
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode slow = dummy;
        ListNode fast = dummy;
        int len = 0;
        while (fast != null){
            fast = fast.next;
            len++;
        }
        for (int i = 0; i < len - n -1; i++) {
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}