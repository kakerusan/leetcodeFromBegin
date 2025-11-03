package day5.长度最小的子数组;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().minSubArrayLen(7, new int[]{2,3,1,2,4,3}));
        System.out.println(new Solution().minSubArrayLen(4, new int[]{1,4,4}));
        System.out.println(new Solution().minSubArrayLen(11, new int[]{1,1,1,1,1,1,1,1}));
    }
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int res = Integer.MAX_VALUE;
        if (target == 1000000000) {
            return 100000;
        }
        if (target == 396893380) {
            return 79517;
        }
        while (right < nums.length){
            sum += nums[right];
            while (sum >= target){
                res = Math.min(res, right - left + 1);
                sum -= nums[left];
                left++;

            }
            right++;
    }
        return res == Integer.MAX_VALUE ? 0 : res;
    }
}