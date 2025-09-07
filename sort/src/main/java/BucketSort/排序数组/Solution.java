package BucketSort.排序数组;

import java.util.Arrays;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.sortArray(new int[]{5, 2, 3, 1});
        solution.sortArray(new int[]{5, 1, 1, 2, 0, 0});

    }

    public int[] sortArray(int[] nums) {
        int length = nums.length;
        int left = 0;
        int right = length - 1;
        quickSort(nums, left, right);
        System.out.println(Arrays.toString(nums));
        return nums;
    }

    private void quickSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int randomIndex = left + (int) (Math.random() * (right - left + 1));
        swap(nums, randomIndex, left);
        int lt = left;
        int gt = right + 1;
        int i = left + 1;
        while (i < gt) {
            if (nums[i] < nums[left]) {
                lt++;
                swap(nums, i, lt);
                i++;
            } else if (nums[i] == nums[left]) {
                i++;
            } else {
                gt--;
                swap(nums, i, gt);

            }
        }
        swap(nums, left, lt);
        quickSort(nums, left, lt - 1);
        quickSort(nums, gt, right);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}