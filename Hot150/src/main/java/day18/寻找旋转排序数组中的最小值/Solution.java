package day18.寻找旋转排序数组中的最小值;

class Solution {
    public static void main(String[] args) {
        int[] nums = {3,4,5,1,2};
        System.out.println(new Solution().findMin(nums));
    }
    public int findMin(int[] nums) {
        if (nums.length == 1){
            return nums[0];
        }
        int left = 0;
        int right = nums.length - 1;

        while (left < right){
            int mid = left + (right - left) / 2;
            // 判断mid和right的大小关系
            //右边值比mid大，说明mid在旋转点左边，最小值在mid的右边
            if (nums[mid] > nums[right]){
                left = mid + 1;

            }
            //右边值比mid小，说明mid在旋转点右边，最小值在mid的左边
            else {
                right = mid;
            }
        }
        return nums[left];
    }
}