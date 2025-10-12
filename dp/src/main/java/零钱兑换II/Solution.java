package 零钱兑换II;

class Solution {
    public int change(int amount, int[] coins) {
        //dp[i] 表示凑成 i 的硬币组合数
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        //完全背包问题从前到后遍历
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                if (i - coin >= 0) {
                    dp[i] += dp[i - coin];
                }
            }
        }
        return dp[amount];
    }
}