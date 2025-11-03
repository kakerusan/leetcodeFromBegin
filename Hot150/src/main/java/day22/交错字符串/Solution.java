package day22.交错字符串;

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length();
        int m = s2.length();
        int t = s3.length();

        // 长度不匹配直接返回false
        if (n + m != t) {
            return false;
        }

        // dp[i][j] 表示 s1的前i个字符 和 s2的前j个字符 能否交错组成 s3的前i+j个字符
        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true;

        // 初始化第一行：s1为空，只考虑s2
        for (int j = 1; j <= m; j++) {
            dp[0][j] = dp[0][j-1] && (s2.charAt(j-1) == s3.charAt(j-1));
        }

        // 初始化第一列：s2为空，只考虑s1
        for (int i = 1; i <= n; i++) {
            dp[i][0] = dp[i-1][0] && (s1.charAt(i-1) == s3.charAt(i-1));
        }

        // 填充dp表
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                // 当前位置的字符在s3中的索引
                int p = i + j - 1;

                // 两种情况：s1的第i个字符匹配 或 s2的第j个字符匹配
                dp[i][j] = (dp[i-1][j] && s1.charAt(i-1) == s3.charAt(p)) ||
                        (dp[i][j-1] && s2.charAt(j-1) == s3.charAt(p));
            }
        }

        return dp[n][m];
    }
}
