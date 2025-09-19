package 下一个更大元素II;

import java.util.Arrays;
import java.util.Stack;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] ints = solution.nextGreaterElements(new int[]{1, 2, 1});
        for (int anInt : ints) {
            System.out.print(anInt + " ");
        }
        System.out.println();
        int[] ints1 = solution.nextGreaterElements(new int[]{1, 2, 3, 4, 3});
        for (int anInt : ints1) {
            System.out.print(anInt + " ");
        }

    }

    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        Stack<Integer> stack = new Stack<>();
        // 循环两次数组长度来模拟循环数组
        for (int i = 0; i < n * 2; i++) {
            int num = nums[i % n];
            // 当前元素是栈顶元素的下一个更大元素
            while (!stack.isEmpty() && nums[stack.peek()] < num) {
                res[stack.pop()] = num;
            }
            // 只将第一次遍历的索引入栈
            if (i < n) {
                stack.push(i);
            }
        }
        return res;
    }
}