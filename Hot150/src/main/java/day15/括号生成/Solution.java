package day15.括号生成;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> generateParenthesis(int n) {
        if (n == 0){
            return new ArrayList<>();
        }
        List<String> res = new ArrayList<>();
        StringBuilder path = new StringBuilder();
        backtrack(res, path, n, n);
        return res;
    }

    private void backtrack(List<String> res, StringBuilder path, int left, int right) {
        // 左右括号都用完了，添加结果
        if (left == 0 && right == 0) {
            res.add(path.toString());
            return;
        }

        // 只有当左括号剩余数量大于0时，才能添加左括号
        if (left > 0) {
            path.append('(');
            backtrack(res, path, left - 1, right);
            path.deleteCharAt(path.length() - 1);
        }

        // 只有当右括号剩余数量大于左括号剩余数量时，才能添加右括号
        // 这样确保生成的括号序列始终是有效的
        if (right > left) {
            path.append(')');
            backtrack(res, path, left, right - 1);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
