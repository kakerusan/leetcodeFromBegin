package day15.电话号码的字母组合;

import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final
    String[] KEYS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> res = new ArrayList<>();
        backtrack(digits, 0, new StringBuilder(), res);
        return res;
        
    }

    private void backtrack(String digits, int i, StringBuilder stringBuilder, List<String> res) {
        if (i == digits.length()) {
            res.add(stringBuilder.toString());
            return;
        }
        String letters = KEYS[digits.charAt(i) - '0'];
        for (int j = 0; j < letters.length(); j++) {
            stringBuilder.append(letters.charAt(j));
            backtrack(digits, i + 1, stringBuilder, res);
            // 回溯
            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        }

    }
}