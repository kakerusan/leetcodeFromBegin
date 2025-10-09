package 零钱兑换;

import java.util.Arrays;

public class Solution {

    public int coinChange(int[] coins, int amount) {
        // 给 0 占位
        int[] dp = new int[amount + 1];
        // 注意：因为要比较的是最小值，这个不可能的值就得赋值成为一个较大的值
        // 初始化
        Arrays.fill(dp, amount + 1);

        dp[0] = 0;
        // 递推开始
       for (int i = 1; i <= amount; i++) {
           for (int j = 0; j < coins.length; j++) {
               if (i >= coins[j] && dp[i - coins[j]] != amount + 1) {
                   dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
               }

           }

       }
       return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}

