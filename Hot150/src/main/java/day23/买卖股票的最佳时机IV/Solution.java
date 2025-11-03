package day23.买卖股票的最佳时机IV;

class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (k == 0 || n <= 1){
            return 0;
        }

        // 如果k大于n/2，则相当于可以无限次交易
        if (k > n / 2) {
            return maxProfitUnlimited(prices);
        }

        // dp[i][j] 表示第i天结束后，处于第j个状态的最大利润
        // 其中 j=0表示没有交易，j为奇数表示买入第(j+1)/2次，j为偶数表示卖出第j/2次
        int[][] dp = new int[n][2 * k + 1];

        // 初始化第一天的状态
        dp[0][0] = 0; // 第一天不操作
        for (int j = 1; j < 2 * k + 1; j++) {
            if (j % 2 == 1) { // 奇数状态表示买入
                dp[0][j] = -prices[0];
            } else { // 偶数状态表示卖出
                dp[0][j] = 0;
            }
        }

        // 状态转移方程
        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i-1][0]; // 一直不操作
            for (int j = 1; j < 2 * k + 1; j++) {
                if (j % 2 == 1) {
                    // 奇数状态：买入状态
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - 1] - prices[i]);
                } else {
                    // 偶数状态：卖出状态
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - 1] + prices[i]);
                }
            }
        }
        return dp[n - 1][2 * k];
    }

    // 处理无限次交易的情况
    private int maxProfitUnlimited(int[] prices) {
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                maxProfit += prices[i] - prices[i - 1];
            }
        }
        return maxProfit;
    }
}
