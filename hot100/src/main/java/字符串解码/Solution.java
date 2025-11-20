package 字符串解码;

import java.util.Stack;

class Solution {
    public String decodeString(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<Integer> sumStack = new Stack<>();
        Stack<String> charStack = new Stack<>();
        int cnt = 0;
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c=='[') {
                sumStack.push(cnt);
                cnt = 0;
                charStack.push(sb.toString());
                sb.delete(0, sb.length());
            } else if (c==']') {
                int sum = sumStack.pop();
                StringBuilder temp = new StringBuilder();
                temp.repeat(sb.toString(),sum);
                String str = charStack.pop();
                sb = new StringBuilder(str);
                sb.append(temp);
            } else if (Character.isDigit(c)) {
                cnt = cnt*10+Integer.parseInt(String.valueOf(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}