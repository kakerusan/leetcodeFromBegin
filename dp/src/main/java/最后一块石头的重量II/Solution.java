package 最后一块石头的重量II;

class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum = 0;
        for (int stone : stones) {
            sum += stone;
        }
        int target = sum / 2;
        int[] dp = new int[target + 1];
        for (int stone : stones) {
            for (int i = target; i >= stone; i--) {
                dp[i] = Math.max(dp[i], stone + dp[i - stone]);
                if (dp[i] == target) {
                    return sum - 2 * dp[i];
                }
            }
        }
        return sum - 2 * dp[target];
    }
}