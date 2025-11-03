package day8.逆波兰表达式求值;

import java.util.Stack;

class Solution {
    public int evalRPN(String[] tokens) {
        // 使用栈存储操作数
        Stack<Integer> stack = new Stack<>();

        // 遍历每个token
        for (String token : tokens) {
            switch (token) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    stack.push(-stack.pop() + stack.pop());
                    break;
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    Integer pop1 = stack.pop();
                    stack.push(stack.pop() / pop1);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
                    break;
            }

        }
        return stack.pop();
    }
    public static void main(String[] args) {
//        System.out.println(new Solution().evalRPN(new String[]{"2", "1", "+", "3", "*"}));
        System.out.println(new Solution().evalRPN(new String[]{"4", "13", "5", "/", "+"}));
    }
}