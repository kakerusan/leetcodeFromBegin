package mergeSort.合并两个有序数组;

import java.util.Arrays;

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if (n == 0){
            return;
        }
        int[] temp = new int[m];
        System.arraycopy(nums1, 0, temp, 0, m);
        int nums1Index = 0;
        int nums2Index = 0;
        while (nums1Index < m && nums2Index < n){
            if (temp[nums1Index] <= nums2[nums2Index]){
                nums1[nums1Index + nums2Index] = temp[nums1Index];
                nums1Index++;
            }
            else{
                nums1[nums1Index + nums2Index] = nums2[nums2Index];
                nums2Index++;
            }

        }

        while (nums1Index < m){
            nums1[nums1Index + nums2Index] = temp[nums1Index];
            nums1Index++;
        }
        while (nums2Index < n){
            nums1[nums1Index + nums2Index] = nums2[nums2Index];
            nums2Index++;
        }

    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        solution.merge(nums1, 3, new int[]{2,5,6}, 3);
        System.out.println(Arrays.toString(nums1));

    }
}