package 字符串中的回溯问题.字母大小写全排列;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        if (n == 0) {
            return ans;
        }
        StringBuilder path = new StringBuilder();
        dfs(n, n, path, ans);
        return ans;
        
    }

    private void dfs(int left, int right, StringBuilder path, List<String> ans) {
        //如果左括号和右括号都为0，说明已经生成了一个合法括号组合
        if (left == 0 && right == 0) {
            ans.add(path.toString());
            return;
        }
        if (left > 0){
            path.append('(');
            dfs(left - 1, right, path, ans);
            path.deleteCharAt(path.length() - 1);
        }
        if (right > left){
            path.append(')');
            dfs(left, right - 1, path, ans);
            path.deleteCharAt(path.length() - 1);
        }
    }
}