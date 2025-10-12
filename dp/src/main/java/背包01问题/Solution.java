package 背包01问题;

public class Solution {

    public int backpack01(int W, int[] weights, int[] values) {
        int N = weights.length;
        if (N == 0) {
            return 0;
        }

        int[] dp = new int[W + 1];
        // 注意：这里 i 从 1 开始，到 N 结束，N 可以取到
        for (int i = 1; i <= N; i++) {
            // 注意：这里 j 从 W 开始，到 重量到达对应序号的包的时候结束 结束，0 可以取到
            for (int j = W; j >= weights[i - 1]; j--) {
                dp[j] = Math.max(dp[j], dp[j - weights[i - 1]] + values[i - 1]);
            }
        }
        return dp[W];
    }
}
