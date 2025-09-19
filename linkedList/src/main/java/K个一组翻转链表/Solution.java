package K个一组翻转链表;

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
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode listNode = solution.reverseKGroup(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))), 3);
        while (listNode != null) {
            System.out.print(listNode.val + " ");
            listNode = listNode.next;
        }
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || head.next == null || k == 1){
            return head;
        }

        ListNode dummy = new ListNode(0, head);
        ListNode pre = dummy;
        while (true) {
            ListNode end = pre;
            for (int i = 0; i < k; i++) {
                if (end.next == null) {
                    return dummy.next;
                }
                end = end.next;
            }
            //保存下一组的起始节点
            ListNode nextGroupStart = end.next ;
            ListNode[] reversed = reverse(pre.next, end);
            ListNode newHead = reversed[0]; // 翻转后的头节点
            ListNode newTail = reversed[1]; // 翻转后的尾节点

            // 连接翻转后的链表
            pre.next = newHead;
            newTail.next = nextGroupStart;

            // 更新pre指针，为下一组翻转做准备
            pre = newTail;
        }
    }

    private ListNode[] reverse(ListNode head, ListNode end) {
        ListNode prev = null;
        ListNode cur = head;
        while (cur != end) {
            //头插法
           ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        //返回新的头节点和尾节点
        return new ListNode[]{prev, head};
    }



    /*public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || head.next == null || k == 1) {
            return head;
        }
        ListNode dummy = new ListNode(0, head);
        //保存每次翻转的前一个节点
        ListNode pre = dummy;

        ListNode cur = dummy;
        while (true) {
            ListNode end = pre;
            //检查后面还满不满足k个节点
            for (int i = 0; i < k; i++) {
                if (end.next == null) {
                    return dummy.next;
                }
                end = end.next;
            }
            // 保存下一组的起始节点
            ListNode nextGroupStart = end.next;

            // 翻转pre.next到end之间的节点
            ListNode[] reversed = reverse(pre.next, end);
            ListNode newHead = reversed[0]; // 翻转后的头节点
            ListNode newTail = reversed[1]; // 翻转后的尾节点

            // 连接翻转后的链表
            pre.next = newHead;
            newTail.next = nextGroupStart;

            // 更新pre指针，为下一组翻转做准备
            pre = newTail;
        }

    }

    // 翻转从head到end（包含）的链表，返回新的头节点和尾节点
    private ListNode[] reverse(ListNode head, ListNode end) {
        ListNode prev = null;
        ListNode current = head;
        ListNode endNext = end.next;

        // 标准的链表翻转操作
        while (current != endNext) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        // 返回新的头节点和尾节点
        return new ListNode[]{prev, head}; // prev是新头节点，head是新尾节点
    }*/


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