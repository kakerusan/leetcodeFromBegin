package mergeSort.旋转数组;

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
        solution.rotate(new int[]{1,2,3,4,5,6,7}, 3);
    }
}



