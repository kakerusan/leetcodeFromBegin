package 删除排序链表中的重复元素;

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
        ListNode listNode = solution.deleteDuplicates(new ListNode(0, new ListNode(0, new ListNode(0))));
        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
    }
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        ListNode dummy = new ListNode(Integer.MAX_VALUE, head);
        ListNode cur = head;
        ListNode pre = dummy;
        while (cur != null){
           if (pre.val  == cur.val){
               pre.next = cur.next;
               cur = cur.next;
           }else  {
               pre = cur;
               cur = cur.next;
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