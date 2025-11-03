package day9.反转链表II;

import day9.ListNode;

class Solution {
    public static void main(String[] args) {
        ListNode x = new Solution().reverseBetween
                (new ListNode(1, new ListNode
                        (2, new ListNode(3, new ListNode
                                (4, new ListNode(5))))), 2, 4);
        while (x != null) {
            System.out.println(x.val);
            x = x.next;
        }
        System.out.println();
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        //pre 是 left - 1 的前一个节点
        ListNode pre = dummy;

        for (int i = 0; i < left - 1; i++) {
            pre = pre.next;
        }

        // 反转区间的第一个节点
        ListNode cur = pre.next;

        // 头插法实现区间反转
        for (int i = 0; i < right - left; i++) {
            ListNode next = cur.next;
            cur.next = next.next;
            next.next = pre.next;
            pre.next = next;
        }


        return dummy.next;
    }

}