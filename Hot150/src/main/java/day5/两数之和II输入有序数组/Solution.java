package day5.两数之和II输入有序数组;

import java.util.Arrays;

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right){
            int sum = numbers[left] + numbers[right];
            if(sum == target){
                return new int[]{left+1,right+1};
            }

            if(sum > target){
                right--;
            }
            if(sum < target){
                left++;
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
       int[] nums = {0,0,3,4};
       System.out.println(Arrays.toString(new Solution().twoSum(nums,0)));
       System.out.println(Arrays.toString(new Solution().twoSum(nums,4)));
    }
}