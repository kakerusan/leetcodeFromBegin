package starStudio.寻找旋转排序数组中的最小值;

public class Soulution {
    public int search(int[] nums) {
        int length = nums.length;

        if (length==1){
            return nums[0];
        }
        int left=0;
        int right=length-1;
        // 二分查找

        while (left<right){
            // 为什么用[mid,right]来判断？因为原本数组是增序的，求最小数要抛弃大的数
            int mid= left + (right-left)/2;
            if (nums[mid]>nums[right]){
                left=mid+1;
            }else if (nums[mid]<nums[right]){
                right=mid;
            }else {
                right--;
            }

        }
        return nums[left];



    }

    public int findMin(int[] nums) {
        return 1;
    }
}
