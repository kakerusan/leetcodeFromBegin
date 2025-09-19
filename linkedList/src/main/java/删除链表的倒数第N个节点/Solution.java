package 删除链表的倒数第N个节点;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

/*    public ListNode removeNthFromEnd(ListNode head, int n) {
        // 先获得链表的长度


        ListNode dummyNode = new ListNode(-1);
        dummyNode.next = head;
        int len = 0;
        ListNode curNode = dummyNode;
        while (curNode.next != null) {
            len++;
            curNode = curNode.next;
        }
        curNode = dummyNode;
        // 从虚拟头结点开始走 len - n 步
        for (int i = 0; i < len - n; i++) {
            curNode = curNode.next;
        }

        // 删除结点，先声明待删除结点
        ListNode deleteNode = curNode.next;
        // 再修改指针指向
        curNode.next = deleteNode.next;
        // 删除结点的 next 指针释放引用
        deleteNode.next = null;
        return dummyNode.next;
    }*/

    //使用双指针
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummyNode = new ListNode(-1);
        dummyNode.next = head;
        ListNode first = dummyNode;
        ListNode second = dummyNode;
        for (int i = 0; i < n; i++) {
            first = first.next;
        }
        while (first.next != null) {
            first = first.next;
            second = second.next;
        }
        ListNode deleteNode = second.next;
        second.next = deleteNode.next;
        deleteNode.next = null;
        return dummyNode.next;
    }



    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}