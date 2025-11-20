package 链表.反转链表;


import 链表.ListNode;

class Solution {
    public ListNode reverseList(ListNode head) {
        if (head==null) return head;
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        while (head.next!=null){
            ListNode next = head.next;
            head.next = next.next;
            next.next=dummy.next;
            dummy.next=next;
        }
        return dummy.next;


    }
}


