package 逆波兰表达式求值;

import java.util.Stack;

public class Solution {
    public int evalRPN(String[] tokens) {
        // 使用栈存储操作数
        Stack<Integer> stack = new Stack<>();

        // 遍历每个token
        for (String token : tokens) {
            switch (token) {
                case "+":
                    // 加法运算
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    // 减法运算，注意顺序
                    int b = stack.pop();
                    int a = stack.pop();
                    stack.push(a - b);
                    break;
                case "*":
                    // 乘法运算
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    // 除法运算，注意顺序和向零截断
                    int divisor = stack.pop();
                    int dividend = stack.pop();
                    stack.push(dividend / divisor);
                    break;
                default:
                    // 数字直接入栈
                    stack.push(Integer.parseInt(token));
                    break;
            }
        }

        // 最终栈中只剩一个元素，即为结果
        return stack.pop();
    }
}
