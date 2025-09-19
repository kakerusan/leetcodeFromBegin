package 反转列表2;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode listNode = solution.reverseBetween(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode
                (4, new ListNode(5))))), 2, 4);
        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
        ListNode listNode1 = solution.reverseBetween(new ListNode(1, new ListNode(2)), 1, 1);
        while (listNode1 != null) {
            System.out.println(listNode1.val);
            listNode1 = listNode1.next;
        }

    }


    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        // 创建虚拟头节点，简化边界处理
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // 找到反转区间的前一个节点
        ListNode prev = dummy;
        for (int i = 0; i < left - 1; i++) {
            prev = prev.next;
        }

        // 反转区间的第一个节点
        ListNode current = prev.next;

        // 使用头插法反转区间内的节点
        for (int i = 0; i < right - left; i++) {
            ListNode next = current.next;
            current.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }

        return dummy.next;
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