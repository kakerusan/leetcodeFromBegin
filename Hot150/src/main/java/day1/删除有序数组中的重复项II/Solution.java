package day1.删除有序数组中的重复项II;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 1, 1, 2, 2, 3};
        System.out.println(solution.removeDuplicates(nums));
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
        nums = new int[]{1, 1, 1, 2, 2, 3};
        System.out.println(solution.removeDuplicates2(nums));
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
    public int removeDuplicates(int[] nums) {
        int left = 0;
        int right = 1;
        while (right < nums.length) {
            // 改进：简化条件判断
            if (left < 1 || nums[left - 1] != nums[right]) {
                left++;
                nums[left] = nums[right];
            }
            right++;
        }
        return left + 1;
    }
    public int removeDuplicates2(int[] nums) {
        int k = 0;
        for (int i = 1; i < nums.length; i++) {
            if (k < 1 || nums[k-1] != nums[i]) {
                k++;
            }
            nums[k] = nums[i];
        }
        return k + 1;
    }

    public int removeDuplicates3(int[] nums) {
        if (nums.length <= 2) return nums.length;
        int k = 2;
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}