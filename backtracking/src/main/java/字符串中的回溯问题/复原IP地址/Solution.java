package 字符串中的回溯问题.复原IP地址;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.restoreIpAddresses("25525511135"));
        System.out.println(solution.restoreIpAddresses("0000"));
    }
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        if (s.length() < 4 || s.length() > 12) {
            return ans;
        }
        StringBuilder path = new StringBuilder();
        dfs(s, 0, 0, path, ans);
        return ans;
    }

    /**
     *
     * @param s 要处理的字符串
     * @param index 当前处理的字符的索引
     * @param count 当前已经处理的段数
     * @param path 路径
     * @param ans 结果集
     */
    private void dfs(String s, int index, int count, StringBuilder path, List<String> ans) {
        if (count == 4) {
            if (index == s.length()) {
                // 删除最后的点号并添加结果
                ans.add(path.substring(0, path.length() - 1));
            }
            return;
        }
        for (int i = index; i < index + 3 && i < s.length(); i++) {
            String segment = s.substring(index, i + 1);
            if (isValid(segment)) {

                path.append(segment);
                path.append('.');
                dfs(s, i + 1, count + 1, path, ans);
                path.delete(path.length() - segment.length() - 1, path.length());
            }

        }


    }
    private boolean isValid(String segment) {
        if (segment.charAt(0) == '0') {
            return segment.length() == 1;
        }
        int num = Integer.parseInt(segment);
        return num >= 0 && num <= 255;
    }
}
