package 有效的括号;

import java.util.ArrayDeque;

class Solution {
    public boolean isValid(String s) {
        ArrayDeque<Character> characters = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                characters.push(c);
            }
           else if (c == ')'){
               if (characters.isEmpty() || characters.pop() != '(') {
                   return false;
               }
            }
           else if (c == ']'){
               if (characters.isEmpty() || characters.pop() != '[') {
                   return false;
               }
            }
           else if (c == '}'){
               if (characters.isEmpty() || characters.pop() != '{') {
                   return false;
               }
            }
        }
        return characters.isEmpty();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.isValid("()"));
        System.out.println(solution.isValid("()[]{}"));
        System.out.println(solution.isValid("(]"));
    }
}