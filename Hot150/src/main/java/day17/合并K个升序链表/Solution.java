package day17.合并K个升序链表;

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
    public ListNode mergeKLists(ListNode[] lists) {
        int n = lists.length;

        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while (true) {
            int minIndex = -1;
            for (int i = 0; i < n; i++) {
                if (lists[i] != null) {
                    if (minIndex == -1 || lists[i].val < lists[minIndex].val) {
                        minIndex = i;
                    }
                }
            }
            if (minIndex == -1) {
                break;
            }
            cur.next = lists[minIndex];
            lists[minIndex] = lists[minIndex].next;
            cur = cur.next;
        }
        return dummy.next;
    }
}
class Solution2 {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) {
            return null;
        }
        if (lists.length == 1){
            return lists[0];
        }
        return merge(lists, 0, lists.length - 1);
    }

    private ListNode merge(ListNode[] lists, int i, int j) {
        if (i == j) {
            return lists[i];
        }
        int mid = i + (j - i) / 2;
        ListNode left = merge(lists, i, mid);
        ListNode right = merge(lists, mid + 1, j);
        return mergeTwoLists(left, right);
    }

    private ListNode mergeTwoLists(ListNode left, ListNode right) {
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while (left != null && right != null) {
            if (left.val < right.val) {
                cur.next = left;
                left = left.next;
                cur = cur.next;
            }else {
                cur.next = right;
                right = right.next;
                cur = cur.next;
            }
        }
        cur.next = left != null ? left : right;
        return dummy.next;
    }
}