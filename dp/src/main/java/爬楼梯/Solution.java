package 爬楼梯;

public class Solution {

    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }

        // 初始化，可以不管 0 的值
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        // 递推开始
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}