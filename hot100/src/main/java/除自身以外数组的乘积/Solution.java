package 除自身以外数组的乘积;

import java.util.Arrays;

class Solution {
    public static void main(String[] args) {
        int[] ints = new int[]{1, 2, 3, 4};
        Solution solution = new Solution();
        System.out.println(Arrays.toString(solution.productExceptSelf(ints)));
    }

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int[] leftMutiSum = new int[n];
        int[] rightMutiSum = new int[n];
        leftMutiSum[0] = nums[0];
        rightMutiSum[n - 1] = nums[n - 1];
        for (int i = 1; i < n; i++) {
            leftMutiSum[i] = leftMutiSum[i - 1] * nums[i];
        }
        for (int i = n - 2; i >= 0; i--) {
            rightMutiSum[i] = rightMutiSum[i + 1] * nums[i];
        }
        int[] ans = new int[n];
        ans[0] = rightMutiSum[1];
        ans[n - 1] = leftMutiSum[n - 2];
        for (int i = 1; i < n - 1; i++) {
            ans[i] = leftMutiSum[i - 1] * rightMutiSum[i + 1];
        }
        return ans;
    }
}