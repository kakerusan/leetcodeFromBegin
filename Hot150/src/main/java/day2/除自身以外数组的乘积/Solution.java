package day2.除自身以外数组的乘积;

import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(Arrays.toString(solution.productExceptSelf1(new int[]{1, 2, 3, 4})));
    }

    // 方法一：暴力法  不通过
    public int[] productExceptSelf2(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = 1;
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    res[i] *= nums[j];
                }
            }
        }
        return res;
    }

    //不允许使用除法
    public int[] productExceptSelf(int[] nums) {
        long sum = 1;
        for (int num : nums) {
            sum *= num;
        }
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            res[i] = (int) (sum / nums[i]);
        }
        return res;
    }

    // 方法三：动态规划
    public int[] productExceptSelf1(int[] nums) {
        int[] res = new int[nums.length];
        res[0] = 1;
        // 前缀积
        for (int i = 1; i < nums.length; i++) {
            res[i] = Math.multiplyExact(res[i - 1], nums[i - 1]);

        }
        int right = 1;
        // 后缀积
        for (int i = nums.length - 1; i >= 0; i--) {
            res[i] *= right;
            right *= nums[i];
        }
        return res;
    }

}