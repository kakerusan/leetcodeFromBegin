package 一和零;

class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        // 创建二维DP数组，dp[i][j]表示使用i个0和j个1能拼出的最大字符串数量
        int[][] dp = new int[m + 1][n + 1];

        // 遍历每个字符串（每个物品）
        for (String str : strs) {
            // 统计当前字符串中0和1的个数
            int zero = (int) str.chars().filter(ch -> ch == '0').count();
            int one = str.length() - zero;

            // 从后往前遍历，避免重复使用同一个字符串
            for (int i = m; i >= zero; i--) {
                for (int j = n; j >= one; j--) {
                    // 状态转移方程：
                    // 对于当前字符串，我们可以选择不使用它，或者使用它
                    // 如果使用它，那么能拼出的最大数量就是dp[i-zero][j-one]+1
                    // 如果不使用它，就是dp[i][j]
                    // 取两者的最大值
                    dp[i][j] = Math.max(dp[i][j], dp[i - zero][j - one] + 1);
                }
            }
        }
        // 返回使用m个0和n个1能拼出的最大字符串数量
        return dp[m][n];
    }
}
