package 最长连续序列;

import java.util.Arrays;

class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n == 0 || n == 1) return n;
        Arrays.sort(nums);
        int maxLen = 1;
        int cur = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i-1]) continue;
            if (nums[i-1]+1== nums[i]) {
                cur++;
                maxLen = Math.max(cur,maxLen);
            }else {
                cur=1;
            }
        }
        return maxLen;

    }
}