package 分割等和子集;

class Solution {

    public static void main(String[] args) {
        int[] nums = {1, 5, 11, 5};
        System.out.println(new Solution().canPartition(nums));
    }


    //在输入数组中是否存在一个子集
    // （子集非空，且每个元素至多只能选择一次），子集中所有元素的和为输入数组所有元素的和的一半。
    public boolean canPartition(int[] nums) {

        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        if (sum % 2 != 0) {
            return false;
        }
        int target = sum / 2;
        // dp[i] 表示是否可以找到和为 i 的子集
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            //每个元素只能使用一次
            //倒序遍历确保在计算 dp[j] 时，使用的 dp[j-num] 是上一轮的状态
            //如果正序遍历，会重复使用同一个元素
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }
        return dp[target];
    }

}