package day9.K个一组翻转链表; /**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

import day9.ListNode;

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
        ListNode listNode = new Solution().reverseKGroup(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))), 3);
        while (listNode != null) {
            System.out.print(listNode.val);
            listNode = listNode.next;
        }
        System.out.println();
        ListNode  listNode1 = new Solution().reverseKGroup(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4)))), 2);
        while (listNode1 != null) {
            System.out.print(listNode1.val);
            listNode1 = listNode1.next;
        }
        System.out.println();
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1 || head.next == null) {
            return head;
        }
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode cur = dummy;
        ListNode pre = dummy;
        while (true) {
            for (int i = 0; i < k; i++) {
                cur = cur.next;
                if (cur == null) {
                    return dummy.next;
                }
            }
            ListNode nextGroupPre = pre.next;

            reserve(pre, k);
            // 下一个组的开始节点的上一个节点，翻转后的头节点， 两个要前面进来的时候一致，后面也要一致
            pre = nextGroupPre;
            cur = pre;
        }
    }

    private void reserve(ListNode pre, int k) {
        ListNode cur = pre.next;
        //头插法
        for (int i = 0; i < k-1; i++) {
            ListNode next = cur.next;
            cur.next = next.next;
            next.next = pre.next;
            pre.next = next;
        }
    }

}