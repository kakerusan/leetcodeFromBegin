package day17.最大子数组和;

import java.util.Arrays;

class Solution {
    public int maxSubArray(int[] nums) {
        int len = nums.length;
        int MaxSum = nums[0];
        int curSum = nums[0];
        for (int i = 1; i < len; i++){
            curSum = Math.max(curSum + nums[i], nums[i]);
            // 更新最大值
            if (curSum > MaxSum){
                MaxSum = curSum;
            }
            // 如果当前值小于0，则重置为0
            if (curSum < 0){
                curSum = 0;
            }
        }
        return MaxSum;
        
    }
}
class Solution2 {
    public int maxSubArray(int[] nums) {
        int len = nums.length;
        int[] dp = new int[len];
        dp[0] = nums[0];
        for (int i = 1; i < len; i++){
            dp[i] = Math.max(dp[i - 1] + nums[i], nums[i]);
        }
        return Arrays.stream(dp).max().getAsInt();
    }
}
class Solution3 {
    public int maxSubArray(int[] nums) {
        int len = nums.length;
        int MaxSum = nums[0];
        int curSum = nums[0];
        for (int i = 1; i < len; i++){
            curSum = Math.max(curSum + nums[i], nums[i]);
            MaxSum = Math.max(MaxSum, curSum);
            if (curSum < 0){
                curSum = 0;
            }
        }
        return MaxSum;
    }
}
