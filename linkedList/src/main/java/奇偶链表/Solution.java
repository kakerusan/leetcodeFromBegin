package 奇偶链表;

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
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode listNode = solution.oddEvenList(head);
        while (listNode != null){
            System.out.print(listNode.val + " ");
            listNode = listNode.next;
        }
        System.out.println(
        );
        ListNode head1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode listNode1 = solution.oddEvenList(head1);
        while (listNode1 != null){
            System.out.print(listNode1.val + " ");
            listNode1 = listNode1.next;
        }

    }
    //会错题意，误以为单数和双数分开
   /* public ListNode oddEvenList(ListNode head) {
        ListNode oddDummy = new ListNode();
        ListNode evenDummy = new ListNode();
        ListNode odd = oddDummy;
        ListNode even = evenDummy;
        if (head == null) {
            return null;
        }
        ListNode temp = head;
        while (head != null) {
            if (head.val % 2 == 1) {
                //奇数
                odd.next = head;
                odd = odd.next;
                head = head.next;
            } else {
                even.next = head;
                even = even.next;
                head = head.next;
            }
        }
        even.next = null;
        odd.next =null;
        if (temp.val % 2 == 1) {
            odd.next = evenDummy.next;
            return oddDummy.next;
        } else {
            even.next = oddDummy.next;
            return evenDummy.next;
        }
    }*/

    public ListNode oddEvenList(ListNode head) {
        ListNode oddDummy = new ListNode();
        ListNode evenDummy = new ListNode();
        ListNode odd = oddDummy;
        ListNode even = evenDummy;
        if (head == null) {
            return null;
        }
        while (head != null && head.next != null){
            odd.next = head;
            odd = odd.next;
            head = head.next;
            even.next = head;
            even = even.next;
            head = head.next;}
        if (head != null){
            odd.next = head;
            odd = odd.next;
        }
        even.next = null;
        odd.next = evenDummy.next;
        return oddDummy.next;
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