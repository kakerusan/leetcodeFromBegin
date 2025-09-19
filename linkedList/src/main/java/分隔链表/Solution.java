package 分隔链表;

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
    public ListNode partition(ListNode head, int x) {
        // 创建两个虚拟头节点，分别用于存储小于x和大于等于x的节点
        ListNode smallerHead = new ListNode(0);
        ListNode greaterHead = new ListNode(0);

        // 创建两个指针分别指向两个链表的当前位置
        ListNode smaller = smallerHead;
        ListNode greater = greaterHead;

        // 遍历原链表
        while (head != null) {
            if (head.val < x) {
                // 如果当前节点值小于x，加入smaller链表
                smaller.next = head;
                smaller = smaller.next;
            } else {
                // 如果当前节点值大于等于x，加入greater链表
                greater.next = head;
                greater = greater.next;
            }
            head = head.next;
        }

        // 断开greater链表的最后一个节点，防止形成环
        greater.next = null;
        // 连接两个链表：smaller链表的末尾连接greater链表的头部
        smaller.next = greaterHead.next;

        // 返回合并后链表的头节点
        return smallerHead.next;
    }

    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}