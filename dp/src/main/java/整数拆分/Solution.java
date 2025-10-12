package 整数拆分;

import java.util.Arrays;

public class Solution {
    private int[] dp;
    public int integerBreak(int n) {
        dp=new int[n+1];
        Arrays.fill(dp, -1);
        return dfs(n);
    }

  private int dfs(int n) {
        // 如果n <= 1，则返回1  递归中止
        if (n <= 1) {
            return 1;
        }
        // 如果已经计算过，则直接返回
        if (dp[n] != -1) {
            return dp[n];
        }
        int res = 0;

        for (int i = 1; i < n; i++) {
            res = Math.max(res,Math.max(i*dfs(n-i),i*(n-i)));

        }
        return dp[n] = res;
  }
}
