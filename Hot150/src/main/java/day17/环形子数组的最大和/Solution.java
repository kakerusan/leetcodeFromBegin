package day17.环形子数组的最大和;

class Solution {

    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;
        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;
        int curMax = 0;
        int curMin = 0;

        for (int num : nums) {
            total += num;
            curMax = Math.max(curMax + num, num);
            maxSum = Math.max(maxSum, curMax);
            curMin = Math.min(curMin + num, num);
            minSum = Math.min(minSum, curMin);
        }

        // 如果所有数都为负数，则返回普通最大子数组和
        if (maxSum < 0) {
            return maxSum;
        }

        // 否则返回普通最大子数组和与环形最大子数组和的最大值
        return Math.max(maxSum, total - minSum);
    }

}