package day18.寻找峰值;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        System.out.println(new Solution().findPeakElement(nums));

    }

    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (mid != nums.length - 1
                    && nums[mid] > nums[mid + 1] && mid > 0 && nums[mid] > nums[mid - 1]) {
                return mid;
            }
            //左区间必有峰值
            if (nums[mid] > nums[mid + 1]) {
                right = mid;

            }
            //右区间必有峰值
            else  {
                // 右区间无值
                left = mid + 1;
            }

        }
        return left;
    }
}