package 最长递增子序列;

import java.util.Arrays;

class Solution {
    static void main() {
        int[] nums = new int[]{1,3,6,7,9,4,10,5,6};
        Solution solution = new Solution();
        System.out.println(solution.lengthOfLIS(nums));
    }
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length+1];
        Arrays.fill(dp,1);
        for (int i = 1; i < nums.length; i++) {

            for (int j = 0; j < i; j++) {
                if (nums[i]>nums[j]){
                    dp[i] = Math.max(dp[i],dp[j]+1);
                }
            }
        }

        return Arrays.stream(dp).max().getAsInt();
        
    }
}