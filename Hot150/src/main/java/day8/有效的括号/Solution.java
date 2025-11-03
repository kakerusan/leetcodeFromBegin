package day8.有效的括号;

import java.util.ArrayDeque;

class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }
        ArrayDeque<Character> characters = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                characters.push(c);
            }
            else if (characters.isEmpty()) {
                return false;
            }
            else if (c == ')'){
                if (characters.pop() != '(') {
                    return false;
                }
            }
            else if (c == ']'){
                if (characters.pop() != '[') {
                    return false;
                }
            }
            else if (c == '}'){
                if (characters.pop() != '{') {
                    return false;
                }
            }
        }
        return characters.isEmpty();
    }
}