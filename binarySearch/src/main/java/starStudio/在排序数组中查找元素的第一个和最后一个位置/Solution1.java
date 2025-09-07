package starStudio.在排序数组中查找元素的第一个和最后一个位置;
public class Solution1 {
    public int[] searchRange(int[] nums, int target) {
        int right = nums.length - 1;
        int left = 0;
        int[] ints = {-1, -1};
        if (nums.length == 0){
            return ints;
        }
        int end = binarySearch(nums, target + 0.5, left, right)-1;
        //用了 target ± 0.5 而不是 target ± 1 呢？
        // 因为已知数组内元素是可重复的并不意味着只有 target 可能重复，
        // 且已知 nums 为整数集，
        if (end == -1 || nums[end] != target) {
            return ints;
        }
        int start = binarySearch(nums, target - 0.5, left, end);
        return new int[]{start, end};


    }

    public int binarySearch(int[] nums, double target, int left, int right) {

        while (left < right) {
            int mid = left + (right - left + 1) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid ;
            }
        }
        return (nums[left] > target) ? left : left + 1;


    }


}


/*public class Solution1 {
    public int[] searchRange(int[] nums, int target) {
        if (nums.length == 0) {
            return new int[] { -1, -1 };
        }
        int end = search(nums, 0, nums.length - 1, target + 0.5) - 1;
        if (end == -1 || nums[end] != target) {
            return new int[] { -1, -1 };
        }
        int start = search(nums, 0, end - 1, target - 0.5);
        return new int[] { start, end };
    }

    private int search(int[] nums, int left, int right, double target) {
        while (left < right) {
            int middle = (left + right + 1) / 2;
            if (nums[middle] > target) {
                right = middle - 1;
            } else {
                left = middle;
            }
        }
        return (nums[left] > target) ? left : left + 1;
    }
}*/


