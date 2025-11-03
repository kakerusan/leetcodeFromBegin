package day18.在排序数组中查找元素的第一个和最后一个位置;

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int[] ints = {-1, -1};
        if (nums.length == 0){
            return ints;
        }
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                int leftIndex = mid;
                int rightIndex = mid;
                while (leftIndex >= 0 && nums[leftIndex] == target) {
                    leftIndex--;
                }
                while (rightIndex < nums.length && nums[rightIndex] == target) {
                    rightIndex++;
                }
                return new int[]{leftIndex + 1, rightIndex - 1};
            }
           else if (nums[mid] > target) {
                right = mid - 1;
            }
           else {
                left = mid + 1;
            }
        }
        return ints;
    }
}