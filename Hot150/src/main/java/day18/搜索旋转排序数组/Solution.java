package day18.搜索旋转排序数组;

class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            // 左边有序
            if (nums[mid] >= nums[left]) {
                // target 在左边
                if (nums[mid] > target && nums[left] <= target) {
                    right = mid - 1;
                }// target 在右边
                else {
                    left = mid + 1;
                }
            } // 右边有序
            else {
                if (nums[mid] < target && nums[right] >= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;

    }
}