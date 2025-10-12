package 最长公共子串;

class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        //不要求连续的子序列
        //text1 = "abcde", text2 = "ace" 为例，
        // text1 和 text2 都以字符 e 结尾，e 肯定属于它们的公共子序列，所以接下来问题就转化成：
        // 求解 abcd 与 ac 的最长公共子序列。

        //abcd 与 ac 的最长公共子序列的长度是这样求的：
        // 分别去掉它们的末尾的字符，再与另一个字符串递归求解最长公共子串，因此总共就有以下两种情况：
        //abc 与 ac 的最长公共子序列的长度；
        //abcd 与 a 的最长公共子序列的长度。

        int m = text1.length(), n = text2.length();
        if (m * n == 0) {
            return 0;
        }
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++){
            dp[i][0] = 0;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = 0;
        }

        char[] charArray1 = text1.toCharArray();
        char[] charArray2 = text2.toCharArray();
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (charArray1[i - 1] == charArray2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }
                else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }

            }
        }
        return dp[m][n];
    }
}