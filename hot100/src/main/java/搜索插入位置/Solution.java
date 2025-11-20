package 搜索插入位置;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
//        System.out.println(solution.searchInsert(new int[]{1,3,5,6}, 5));
        System.out.println(solution.searchInsert(new int[]{1,3,5,6}, 2));
        System.out.println(solution.searchInsert(new int[]{1,3,5,6}, 7));
        System.out.println(solution.searchInsert(new int[]{100}, 7));

    }
    public int searchInsert(int[] nums, int target) {
        int n = nums.length;
        if (n == 1) {
            return target > nums[0] ? 1 : 0;
        }
        int left =0;
        int right =n-1;
        while (left<=right){
            int mid = left + (right - left) / 2;
            if (nums[mid]==target){
                return mid;
            }
            if (nums[mid]>target){
                right=mid-1;
            }
            else {
                left=mid+1;
            }

        }

      return left;

    }
}