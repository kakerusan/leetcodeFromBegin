package 双指针.两数之和II输入有序数组;

import java.util.Arrays;

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        int[] res = new int[2];
        while (left < right) {
            if (numbers[left] + numbers[right] == target) {
                res[0] = left + 1;
                res[1] = right + 1;
                break;
            }
            //减枝1
            if (numbers[left] + numbers[right] > target) {
               while (left < right && numbers[right] == numbers[right - 1]){
                   right--;
               }
               right--;
            }
            //减枝2
            else if (numbers[left] + numbers[right] < target) {
               while (left < right && numbers[left] == numbers[left + 1]){
                   left++;
               }
               left++;
            }

        }
        return res;


    }
    public static void main(String[] args) {
        Solution solution = new Solution();
//        System.out.println(Arrays.toString(solution.twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(solution.twoSum(new int[]{2,3,4}, 6)));
    }
}