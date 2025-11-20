package 编辑距离;

class Solution {
    static void main() {
        System.out.println(new Solution().minDistance("sea", "ate"));
    }

    public int minDistance(String word1, String word2) {

        int n = word1.length();
        int m = word2.length();
        if (n * m == 0) {
            return n + m;
        }

        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i < n + 1; i++) {
            dp[i][0] = i;
        }
        for (int i = 0; i < m + 1; i++) {
            dp[0][i] = i;
        }
        char[] charArray1 = word1.toCharArray();
        char[] charArray2 = word2.toCharArray();
        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                if (charArray1[i-1] == charArray2[j-1]) {
                  dp[i][j]= dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.min(java.lang.Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1), dp[i - 1][j - 1] + 1);
                }
            }
        }
        return dp[n][m];

    }
}
