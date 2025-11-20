package 分割等和子集;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

class Solution {
    public boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        if (sum%2 ==1 ){
            return false;
        }

        int target = sum / 2;
        boolean[] dp = new boolean[target +1];
        dp[0] = true;
        for (int num : nums) {
            for (int i = target; i>= num; i--) {
                dp[i] = dp[i] ||dp[i-num];
                if (dp[target]){
                    return true;
                }
            }
        }
        return dp[target];

    }
}

class Solution2{
    public boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        if (sum %2 ==1) return false;
        int target = sum / 2;
        boolean[] dp = new boolean[target+1];

        dp[0] = true;
        for (int i = 0; i < nums.length; i++) {
            for (int j = target; j >= nums[i]; j--) {
                dp[j] = dp[j]||dp[j-nums[i]];
                if (dp[target]){
                    return true;
                }
            }
        }
        return dp[target];
    }
}