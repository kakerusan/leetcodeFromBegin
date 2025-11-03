package day8.简化路径;

import java.util.Stack;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().simplifyPath("/home/"));
        System.out.println(new Solution().simplifyPath("/../"));
    }
    public String simplifyPath(String path) {
        // 使用栈来存储有效的目录名
        Stack<String> stack = new Stack<>();
        // 按 "/" 分割路径
        String[] components = path.split("/");

        for (String component : components) {
            // 如果是 ".." 且栈不为空，则弹出上一级目录
            if ("..".equals(component)) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
            // 如果不是 "."、".." 或空字符串，则入栈
            else if (!".".equals(component) && !component.isEmpty()) {
                stack.push(component);
            }
        }

        // 构建结果路径
        StringBuilder result = new StringBuilder();
        for (String dir : stack) {
            result.append("/").append(dir);
        }

        // 如果栈为空，说明是根目录
        return result.isEmpty() ? "/" : result.toString();
    }

}