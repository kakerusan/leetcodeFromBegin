package day16.排序链表;

import day9.ListNode;

import java.util.ArrayList;
import java.util.Comparator;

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
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy.next;

        ArrayList<ListNode> arrayList = new ArrayList<>();
        while (fast!= null){
            arrayList.add(fast);
            fast = fast.next;
        }
        arrayList.sort(Comparator.comparingInt(a -> a.val));

        // 排序后重新链接
        for (int i = 0; i < arrayList.size() - 1; i++) {
            arrayList.get(i).next = arrayList.get(i + 1);
        }
        arrayList.getLast().next = null;

        return arrayList.getFirst();
    }



}


class Solution2 {
    public ListNode sortList(ListNode head) {

        return mergeSort(head, null);


    }
    public ListNode mergeSort(ListNode head, ListNode tail){
        if(head == null){
            return head;
        }
        if(head.next == tail){
            head.next = null;
            return head;
        }
        ListNode slow = head;
        ListNode fast = head;
        //每次都走到链表中间点
        while (fast != tail && fast.next != tail) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode l1 = mergeSort(head, slow);
        ListNode l2 = mergeSort(slow, tail);
        return merge(l1, l2);
    }

    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        // 比较两个链表，将较小的节点链接到curr
        // 后 续将较大的节点链接到curr

        while (l1 != null && l2 != null) {
            if(l1.val < l2.val){
                curr.next = l1;
                l1 = l1.next;
            }
            else{
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        curr.next = l1 != null ? l1 : l2;
        return dummy.next;
    }

}