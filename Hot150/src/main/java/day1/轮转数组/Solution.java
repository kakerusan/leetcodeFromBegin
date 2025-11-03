package day1.轮转数组;

import java.util.Arrays;

class Solution {
    public void rotate(int[] nums, int k) {
        k = k % nums.length;
        int[] temp = new int[k];
        System.arraycopy(nums, nums.length - k, temp, 0, k);
        System.out.println(Arrays.toString(temp));
        System.arraycopy(nums, 0, nums, k, nums.length - k);
        System.out.println(Arrays.toString(nums));
        System.arraycopy(temp, 0, nums, 0, k);
        System.out.println(Arrays.toString(nums));
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.rotate2(new int[]{1, 2, 3, 4, 5, 6, 7}, 3);
    }

    public void rotate2(int[] nums, int k) {
        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);

    }

    private void reverse(int[] nums, int k, int i) {
        while (k < i) {
            int temp = nums[k];
            nums[k] = nums[i];
            nums[i] = temp;
            k++;
            i--;
        }

    }
}