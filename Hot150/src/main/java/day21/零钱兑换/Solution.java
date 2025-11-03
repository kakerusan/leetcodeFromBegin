package day21.零钱兑换;

class Solution {
    public int coinChange(int[] coins, int amount) {
        // 给 0 占位
        int[] dp = new int[amount + 1];
        // 注意：因为要比较的是最小值，这个不可能的值就得赋值成为一个较大的值
        // 初始化
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            dp[i] = Integer.MAX_VALUE;
            for (int coin : coins) {
                if (i - coin >= 0 && dp[i - coin] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }
}
class Solution2 {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] dp = new int[amount + 1];
        if (amount == 0) return 0;
        for (int i = 1; i <= amount; i++) {
            int min = amount;
            for (int coin : coins) {
                if (coin <= i) {
                    min = Math.min(min, dp[i - coin]);
                }
            }
            dp[i] = min + 1;
        }
        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}
