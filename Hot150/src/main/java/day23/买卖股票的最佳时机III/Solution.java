package day23.买卖股票的最佳时机III;

class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        // 初始化
        int[][] dp = new int[n][4];
        //0 表示只进行一次买操作能获得的最大利润
        // 1 表示进行了一次买操作和一次卖操作能获得的最大利润
        // 2 表示进行两次买操作和一次卖操作能获得的最大利润
        // 3  表示了进行两次买操作和两次卖操作能获得的最大利润
        // dp 表示第 i 天持有股票的利润
        dp[0][0] = -prices[0];
        dp[0][1] = 0;
        dp[0][2] = -prices[0];
        dp[0][3] = 0;
        for (int i = 1; i < n; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], -prices[i]);
            dp[i][1] = Math.max(dp[i - 1][1], dp[i][0] + prices[i]);
            dp[i][2] = Math.max(dp[i - 1][2], dp[i][1] - prices[i]);
            dp[i][3] = Math.max(dp[i - 1][3], dp[i][2] + prices[i]);
        }
        return dp[n - 1][3];
    }
}

class Solution2 {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int hold1 = -prices[0];
        int hold2 = -prices[0];
        int release1 = 0;
        int release2 = 0;
        for (int i = 1; i < n; i++) {
            hold1 = Math.max(hold1, -prices[i]);
            release1 = Math.max(release1, hold1 + prices[i]);
            hold2 = Math.max(hold2, release1 - prices[i]);
            release2 = Math.max(release2, hold2 + prices[i]);
        }
        return release2;
    }
}