package 手撕快速排序;

import java.util.Random;

class Solution {
    private static final Random ramdom = new Random();
    public int[] sortArray(int[] nums) {
        int len = nums.length;
        quickSort(nums,0,len-1);
        return nums;

        
    }

    private void quickSort(int[] nums, int left, int right) {
        if (left>right){
            return;
        }
        int RandomIndex= ramdom.nextInt(right-left+1)+left;
        swap(nums,left,RandomIndex);
        int pivot = nums[left];
        // lt:左基准
        int lt =left;
        //gt: 右基准
        int gt = right+1;
        int i =left+1;
        while (i<gt){
            if (nums[i]<pivot) {
                lt++;
                swap(nums, i, lt);
                i++;
            }
            else if (nums[i]> pivot){
                gt--;
                swap(nums,i,gt);
            }
            else {
                i++;
            }
        }
        swap(nums,left,lt);
        quickSort(nums,left,lt-1);
        quickSort(nums,gt,right);
    }

    private void swap(int[] nums, int left, int randomIndex) {
        int temp = nums[left];
        nums[left]= nums[randomIndex];
        nums[randomIndex] = temp;

    }


}