package 删除排序链表中的重复元素II;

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
        ListNode listNode = solution.deleteDuplicates(new ListNode(1, new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(3))))));
        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
    }
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        ListNode dummy = new ListNode(Integer.MAX_VALUE, head);
        ListNode cur = head;
        ListNode next = head.next;
        ListNode pre = dummy;

        while (next != null){
            if (cur.val == next.val){
                while (next != null && cur.val == next.val){
                    next = next.next;
                }
                pre.next = next;
                cur = next;
                if (next == null){
                    break;
                }
                next = next.next;
            }
            else {
                pre = cur;
                cur = next;
                next = cur.next;
            }
        }
        return dummy.next;
    }
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}