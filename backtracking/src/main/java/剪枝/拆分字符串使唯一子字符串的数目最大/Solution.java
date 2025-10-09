package 剪枝.拆分字符串使唯一子字符串的数目最大;

import java.util.HashSet;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxUniqueSplit("ababccc"));
        System.out.println(solution.maxUniqueSplit("aba"));
    }

    /**
     * 计算字符串拆分成唯一子字符串的最大数目
     * @param s 输入字符串
     * @return 最大唯一子字符串数目
     */
    public int maxUniqueSplit(String s) {
        if (s.isEmpty()) {
            return 0;
        }
        HashSet<String> visited = new HashSet<>();
        return dfs(s, 0, visited);
    }

    /**
     * 深度优先搜索计算最大唯一子字符串数目
     * @param s 原字符串
     * @param start 当前处理位置
     * @param visited 已使用的子字符串集合
     * @return 从当前位置开始能获得的最大唯一子字符串数目
     */
    private int dfs(String s, int start, HashSet<String> visited) {
        // 递归终止条件：已处理完整个字符串
        if (start == s.length()) {
            return 0;
        }

        int maxCount = 0;

        // 尝试从当前位置开始的所有可能子字符串
        for (int end = start + 1; end <= s.length(); end++) {
            String substring = s.substring(start, end);

            // 如果当前子字符串未被使用过
            if (!visited.contains(substring)) {
                // 选择当前子字符串
                visited.add(substring);

                // 递归处理剩余部分，并更新最大值
                maxCount = Math.max(maxCount, 1 + dfs(s, end, visited));

                // 回溯：撤销选择
                visited.remove(substring);
            }
        }

        return maxCount;
    }
}
