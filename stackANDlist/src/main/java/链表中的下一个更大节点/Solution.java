package 链表中的下一个更大节点;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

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
        int[] ints = solution.nextLargerNodes(new ListNode(2, new ListNode(1, new ListNode(5))));
        for (int i : ints) {
            System.out.println(i);
        }
    }
    public int[] nextLargerNodes(ListNode head) {
        // 将链表转换为数组便于处理
        List<Integer> list = new ArrayList<>();
        ListNode current = head;
        while (current != null) {
            list.add(current.val);
            current = current.next;
        }

        int n = list.size();
        int[] result = new int[n];
        // 使用单调栈存储索引
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        // 遍历数组
        for (int i = 0; i < n; i++) {
            // 当栈不为空且当前元素大于栈顶索引对应的元素时
            while (!stack.isEmpty() && list.get(stack.peek()) < list.get(i)) {
                int index = stack.pop();
                result[index] = list.get(i);
            }
            stack.push(i);
        }

        return result;
    }



    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}