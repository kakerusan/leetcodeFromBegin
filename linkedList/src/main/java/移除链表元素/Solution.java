package 移除链表元素;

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
        ListNode listNode = solution.removeElements(new ListNode(1, new ListNode(2, new ListNode(6, new ListNode(3, new ListNode(4, new ListNode(5, new ListNode(6))))))), 6);
        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
       /* ListNode listNode1 = solution.removeElements(new ListNode(1, new ListNode(2)), 1);
        while (listNode1 != null) {
            System.out.println(listNode1.val);
        }*/
    }
    public ListNode removeElements(ListNode head, int val) {

        ListNode listNode = new ListNode(0);
        listNode.next = head;
        ListNode next = head;
        ListNode pre = listNode;
        while (next != null){
            if (next.val == val ){
                pre.next = next.next;
            }else {
                pre = pre.next;
            }
            next = next.next;
        }
        return listNode.next;
    }

    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}