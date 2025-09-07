package starStudio.搜索旋转排序数组;

import javax.swing.*;

public class Solution {
    public int search(int[] nums, int target) {
        if (nums.length == 1) {
            if (target != nums[0]) {
                return -1;
            }
            return 0;
        }
        int left = 0;
        int right = nums.length - 1;
        int mid;
        while (left < right) {
            mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                if (nums[left] > nums[right]  ){
                    left = mid+1 ;
                } else {
                    right = mid -1;
                }

            } else if (nums[mid] < target) {
                if (nums[left] > nums[right]) {
                    left = mid +1;
                } else {
                    right = mid -1;
                }
            } else {
                return mid;
            }
        }
        if (nums[left] == target) {
            return left;
        } else {
            return -1;
        }
    }




}






