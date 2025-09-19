package 两数相加;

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
        ListNode listNode = solution.addTwoNumbers(new ListNode(2, new ListNode(4, new ListNode(3))), new ListNode(5, new ListNode(6, new ListNode(4))));

        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
        System.out.println();
        ListNode listNode1 = solution.addTwoNumbers(new ListNode(2, new ListNode(4, new ListNode(9))), new ListNode(5, new ListNode(6, new ListNode(4, new ListNode(9)))));
        while (listNode1 != null) {
            System.out.println(listNode1.val);
            listNode1 = listNode1.next;
        }
    }

    /*    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            if (l1 == null || l2 == null) {
                return null;
            }
            StringBuilder stringBuilder1 = new StringBuilder();
            StringBuilder stringBuilder2 = new StringBuilder();
            while (l1 != null) {
                stringBuilder1.append(l1.val);
                l1 = l1.next;
            }
            while (l2 != null) {
                stringBuilder2.append(l2.val);
                l2 = l2.next;
            }
            long i = Long.valueOf(stringBuilder1.reverse().toString());
            long i1 = Long.valueOf(stringBuilder2.reverse().toString());
            Long sum = i + i1;
            ListNode dummy = new ListNode(-1);
            ListNode head;
            head = dummy;
            if (sum == 0) {
                head.next = new ListNode(0);
                return dummy.next;
            }
            while (sum != 0) {
                head.next = new ListNode((int) (sum % 10));
                sum /= 10;
                head = head.next;
            }
            return dummy.next;
        }*/
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0); // 虚拟头节点
        ListNode current = dummy;
        int carry = 0; // 进位值

        // 当任一链表未遍历完或还有进位时继续循环
        while (l1 != null || l2 != null || carry != 0) {
            // 获取当前节点的值，如果节点为空则为0
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            // 计算当前位的和
            int sum = val1 + val2 + carry;
            carry = sum / 10; // 计算进位
            int digit = sum % 10; // 计算当前位的数字

            // 创建新节点并连接到结果链表
            current.next = new ListNode(digit);
            current = current.next;

            // 移动到下一个节点（如果存在）
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummy.next; // 返回结果链表的头节点
    }

}


class ListNode {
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