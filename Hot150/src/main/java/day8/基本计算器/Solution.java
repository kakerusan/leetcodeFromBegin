package day8.基本计算器;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class test {
    public static void main(String[] args) {
        System.out.println(new Solution2().calculate("1 + 1"));
        System.out.println(new Solution2().calculate("1-(     -2)"));

    }
}

class Solution2 {
    public int calculate(String s) {
        ArrayDeque<Integer> integers = new ArrayDeque<>();
        int sign = 1;
        int result = 0;
        char[] charArray = s.toCharArray();
        int len = s.length();
        for (int i = 0; i < len; i++) {
            char c = charArray[i];
            if (Character.isDigit(c)) {
                int cur = c - '0';
                while (i + 1 < len && Character.isDigit(charArray[i+1])) {
                    cur = cur * 10 + charArray[++i] - '0';
                }
                result += cur * sign;
                continue;
            }
            switch (c) {
                case '+':
                    sign = 1;
                    break;
                case '-':
                    sign = -1;
                    break;
                case '(':
                    integers.push(result);
                    result = 0;
                    integers.push(sign);
                    sign = 1;
                    break;
                case ')':
                    result = integers.pop() * result + integers.pop();
            }
        }
        return result;
    }

}

@Deprecated
class Solution {
    public int calculate(String s) {
        String[] rpn = buildRPN(s);
        return evalRPN(rpn);
    }

    public String[] buildRPN(String s) {
        Stack<Character> operatorStack = new Stack<>();
        List<String> output = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                continue;
            }
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                // 处理多位数字
                StringBuilder num = new StringBuilder();
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num.append(s.charAt(i++));
                }
                i--; // 回退一位
                output.add(num.toString());
            } else if (c == '+' || c == '-') {
                // 判断是否为一元操作符
                // 如果是第一个非空格字符，或者前一个非空格字符是'('或操作符，则为一元操作符
                boolean isUnary = false;
                if (i == 0) {
                    isUnary = true;
                } else {
                    // 查找前一个非空格字符
                    int prevIndex = i - 1;
                    while (prevIndex >= 0 && s.charAt(prevIndex) == ' ') {
                        prevIndex--;
                    }
                    if (prevIndex < 0 || s.charAt(prevIndex) == '(' ||
                            s.charAt(prevIndex) == '+' || s.charAt(prevIndex) == '-' ||
                            s.charAt(prevIndex) == '*' || s.charAt(prevIndex) == '/') {
                        isUnary = true;
                    }
                }

                if (isUnary) {
                    if (c == '-') {
                        // 处理负数，读取后面的数字
                        i++; // 跳过'-'
                        while (i < s.length() && s.charAt(i) == ' ') {
                            i++; // 跳过空格
                        }
                        StringBuilder num = new StringBuilder();
                        while (i < s.length() && Character.isDigit(s.charAt(i))) {
                            num.append(s.charAt(i++));
                        }
                        i--; // 回退一位
                        output.add("-" + num); // 添加负数
                    }
                    // 注意：这里我们跳过了一元加法，因为它不影响数值
                } else {
                    // 处理二元操作符
                    while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                        output.add(String.valueOf(operatorStack.pop()));
                    }
                    operatorStack.push(c);
                }
            } else if (c == '*' || c == '/') {
                // 处理高优先级运算符
                while (!operatorStack.isEmpty() &&
                        (operatorStack.peek() == '*' || operatorStack.peek() == '/')) {
                    output.add(String.valueOf(operatorStack.pop()));
                }
                operatorStack.push(c);
            } else if (c == '(') {
                operatorStack.push(c);
            } else if (c == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    output.add(String.valueOf(operatorStack.pop()));
                }
                operatorStack.pop(); // 弹出左括号
            }
        }

        // 将剩余运算符加入输出
        while (!operatorStack.isEmpty()) {
            output.add(String.valueOf(operatorStack.pop()));
        }

        return output.toArray(new String[0]);
    }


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

}