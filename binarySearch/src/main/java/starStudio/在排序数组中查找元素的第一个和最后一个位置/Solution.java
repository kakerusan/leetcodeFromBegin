package starStudio.在排序数组中查找元素的第一个和最后一个位置;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int[] ints = {-1, -1};
        if (nums.length==0){
            return ints;
        }
        while (left <= right){
            if (nums[left]==target&&nums[right]==target){
                return new int[]{left,right};
            }
            if (nums[left]<target){
                left++;
            }else if (nums[right]>target){
                right--;
            }else {
                left++;
                right--;
            }
        }
        return ints;
    }



}
