package 链表.回文链表;

import 链表.ListNode;
class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head ==null|head.next==null){
            return true;
        }
        if (head.next.next==null){
            return head.val == head.next.val;
        }

        ListNode fast = head;
        ListNode slow = head;
        while (fast.next!=null&&fast.next.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        ListNode curFast = slow.next;
        while (curFast.next!=null){
            ListNode next = curFast.next;
            curFast.next  = next.next;
            next.next = slow.next;
            slow.next = next;
        }
        slow = slow.next;
        while (slow!=null){
            if (head.val !=slow.val){
                return false;
            }
            head = head .next;
            slow = slow.next;
        }

        return true;

    }
}