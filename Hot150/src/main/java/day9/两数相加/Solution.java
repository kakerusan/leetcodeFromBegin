package day9.两数相加;

import day9.ListNode;

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyHead = new ListNode(0);
        ListNode p = l1, q = l2, curr = dummyHead;
        int carry = 0;
        while (p != null || q != null) {
            int x = (p != null) ? p.val : 0;
            int y = (q != null) ? q.val : 0;
            int sum = carry + x + y;
           // 求和 计算进位
            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            // 更新指针
            p = (p != null) ? p.next : null;
            q = (q != null) ? q.next : null;
            curr = curr.next;
        }
        if (carry > 0) {
            curr.next = new ListNode(carry);
        }
        return dummyHead.next;


        
    }
}