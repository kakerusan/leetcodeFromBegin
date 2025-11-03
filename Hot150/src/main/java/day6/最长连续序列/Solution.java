package day6.最长连续序列;

import java.util.Arrays;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().longestConsecutive(new int[]{100,4,200,1,3,2}));
        System.out.println(new Solution().longestConsecutive(new int[]{0,3,7,2,5,8,4,6,0,1}));
        System.out.println(new Solution().longestConsecutive(new int[]{}));
        System.out.println(new Solution().longestConsecutive(new int[]{1}));
        System.out.println(new Solution().longestConsecutive(new int[]{1,2,0,1}));
    }
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0){
            return 0;
        }
        Arrays.sort(nums);
        nums = Arrays.stream(nums).distinct().toArray();
        int left = 0;
        int right = 1;
        int max = 1;
        while (right < nums.length){
            if (nums[right] - nums[right - 1] == 1){
                right++;
                max = Math.max(max, right - left);
            }
            else {
                left = right;
                right++;
                max = Math.max(max, right - left);
            }
        }
        return max;
    }
    public int longestConsecutive2(int[] nums) {
        if (nums.length == 0){
            return 0;
        }
        Arrays.sort(nums);
        int count = 1;
        int max = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] - nums[i - 1] == 1){
                count++;
            }
            else if (nums[i] - nums[i - 1] == 0){
                continue;
            }
            else {
                max = Math.max(max, count);
                count = 1;
            }
        }
        return Math.max(max, count);
    }
}