package 目标和;

import java.util.Arrays;

class Solution {
    /*    public int findTargetSumWays(int[] nums, int target) {
            int sum = 0;
            for (int num : nums) {
                sum += num;
            }

            // 同时检查上界和下界
            if (Math.abs(target) > sum) {
                return 0;
            }

            // 确保 (target + sum) 是非负偶数
            if ((target + sum) % 2 != 0) {
                return 0;
            }
            //背包容量
            //正数集合 P，其中元素前面加 + 号
            //负数集合 N，其中元素前面加 - 号
            *//*

           sum(P) - sum(N) = target
           sum(P) + sum(N) = sum

             两式相加得：
             2 * sum(P) = target + sum
             因此：
             sum(P) = (target + sum) / 2
         *//*

        int bagSize = (target + sum) / 2;

        // bagSize 必须非负
        if (bagSize < 0) {
            return 0;
        }

        int[] dp = new int[bagSize + 1];
        dp[0] = 1;

        for (int num : nums) {
            for (int i = bagSize; i >= num; i--) {
                dp[i] += dp[i - num];
            }
        }

        return dp[bagSize];
    }*/
    public int findTargetSumWays(int[] nums, int S) {
        int sum = Arrays.stream(nums).sum();
        int target = sum * 2 + 1;
        if (S > sum || S < -sum) {
            return 0;
        }

        int len = nums.length;
        int[][] dp = new int[2][target];
        dp[0][nums[0] + sum] = 1;
        dp[0][-nums[0] + sum] += 1;
        for (int i = 1; i < len; i++) {
            // 注意：这里如果不把当前行全部赋值为 0，答案会变多
            Arrays.fill(dp[i % 2], 0);
            for (int j = 0; j < target; j++) {
                // 作为数组下标都不能越界，因此状态转移之前需要做判断
                if (j - nums[i] >= 0) {
                    dp[i % 2][j] += dp[(i - 1) % 2][j - nums[i]];
                }
                if (j + nums[i] < target) {
                    dp[i % 2][j] += dp[(i - 1) % 2][j + nums[i]];
                }
            }
        }
        return dp[(len - 1) % 2][S + sum];
    }


}