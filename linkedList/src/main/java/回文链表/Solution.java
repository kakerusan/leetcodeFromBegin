package 回文链表;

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
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null){
            return true;
        }
        int length = 0;
        ListNode node = head;
        while (node != null){
            length++;
            node = node.next;
        }
        node = head;
        ArrayDeque<ListNode> listNodes = new ArrayDeque<>();

        for (int i = 0; i < length / 2 ; i++) {
            listNodes.push(node);
            node = node.next;
        }
        // 如果链表长度为奇数，跳过中间节点
        if (length % 2 == 1) {
            node = node.next;
        }
        // 比较后半部分与前半部分是否对称
        while (node != null) {
            if (listNodes.pop().val != node.val) {
                return false;
            }
            node = node.next;
        }

        return true;

    }


    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}