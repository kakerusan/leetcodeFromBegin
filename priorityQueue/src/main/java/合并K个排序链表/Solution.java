package 合并K个排序链表;

import java.util.Comparator;
import java.util.PriorityQueue;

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
    /**
     * 合并K个升序链表
     * 使用优先队列(最小堆)来维护所有链表的当前最小节点
     * @param lists K个升序链表的数组
     * @return 合并后的升序链表
     */
    public ListNode mergeKLists(ListNode[] lists) {
        int len = lists.length;
        // 边界条件：如果链表数组为空，直接返回null
        if (len == 0) {
            return null;
        }

        // 创建优先队列(最小堆)，比较器按照节点值升序排列
        // 初始容量设为len，比较器使用lambda表达式比较节点的值
        PriorityQueue<ListNode> listNodes = new PriorityQueue<>(len, Comparator.comparingInt(a -> a.val));

        // 初始化：将每个链表的头节点加入优先队列（如果头节点不为null）
        for (ListNode listNode : lists) {
            if (listNode != null) {
                listNodes.offer(listNode);
            }
        }

        // 创建虚拟头节点，简化链表操作
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy; // cur指向当前已合并链表的最后一个节点

        // 当优先队列不为空时，持续取出最小节点
        while (!listNodes.isEmpty()) {
            // 从优先队列中取出值最小的节点
            ListNode node = listNodes.poll();
            // 将该节点连接到结果链表的末尾
            cur.next = node;
            cur = cur.next; // 移动cur指针到新加入的节点

            // 如果该节点的下一个节点不为null，将其加入优先队列
            if (cur.next != null) {
                listNodes.offer(cur.next);
            }
        }

        // 返回合并后的链表（跳过虚拟头节点）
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