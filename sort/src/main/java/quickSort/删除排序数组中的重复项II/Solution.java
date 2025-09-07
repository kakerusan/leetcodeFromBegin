package quickSort.删除排序数组中的重复项II;

import java.util.Arrays;

class Solution {
   public int removeDuplicates(int[] nums) {
       int length = nums.length;
       if (length < 2){
           return length;
       }
       int j =2 ;
       for (int i = 2; i < length; i++){
           if (nums[i] != nums[j-2]){
               nums[j] = nums[i];
               j++;
           }
       }
       return j;
   }

    public int removeDuplicates2(int[] nums) {
        int[] uniqueNums = Arrays.stream(nums).distinct().toArray();
        System.arraycopy(uniqueNums, 0, nums, 0, uniqueNums.length);
        return uniqueNums.length;
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
//        System.out.println(solution.removeDuplicates(new int[]{1, 1, 2}));
        System.out.println(solution.removeDuplicates(new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}));
    }
}