package 完全平方数;

import java.util.Arrays;

public class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }
        return dp[n];
    }
}
class Solutio1n {
    public int numSquares(int n) {
        if(isPrefectSqare(n)){
            return 1;
        }

        if(isFour(n)){
            return 4;
        }

        for(int i = 1; i*i < n; i++){
            if(isPrefectSqare(n - i * i)){
                return 2;
            }
        }

        return 3;
    }

    public boolean isPrefectSqare(int x){
        int sqare = (int) Math.sqrt(x);
        return sqare * sqare == x;
    }

    public boolean isFour(int x){
        while( x % 4 == 0){
            x /= 4;
        }
        return  x % 8 == 7;
    }
}
