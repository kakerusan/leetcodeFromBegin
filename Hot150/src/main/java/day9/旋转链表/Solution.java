package day9.旋转链表;

import day9.ListNode;

class Solution {
    public static void main(String[] args) {
        ListNode x = new Solution().rotateRight(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))), 2);
        while (x != null) {
            System.out.println(x.val);
            x = x.next;
        }
        System.out.println();
    }

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        ListNode dummy = new ListNode(-1);
        ListNode fast = head;
        int len = 1;
        ListNode slow = dummy;
        while (fast.next != null) {
            len++;
            fast = fast.next;
        }
        if (k % len == 0) {
            return head;
        }
        k = k % len;
        for (int i = 0; i < len - k; i++) {
            slow = slow.next;
        }
        //
        dummy.next = slow.next;
        // 将链表重新连接
        fast.next = head;
        //最后一个节点的next制空
        slow.next = null;
        return dummy.next;
    }
}