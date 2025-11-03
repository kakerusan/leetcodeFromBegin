package day1.合并两个有序数组;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        solution.merge2(nums1, 3, new int[]{2, 5, 6}, 3);

    }

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;
        int temp;

        // 从后往前比较
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                temp = nums1[i];
                nums1[i] = nums1[k];
                nums1[k] = temp;
                i--;
                k--;
            } else {
                temp = nums2[j];
                nums1[k] = nums2[j];
                nums2[j] = temp;
                j--;
                k--;
            }
        }
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
/*        for (int num : nums1) {
            System.out.print(num + " ");
        }*/
    }

    public void merge2(int[] nums1, int m, int[] nums2, int n) {
        // 创建临时数组存储 nums1 的前 m 个元素
        int[] tempNums1 = new int[m];
        System.arraycopy(nums1, 0, tempNums1, 0, m);

        int i = 0, j = 0, k = 0;
        // 从两个数组的开头开始比较
        while (i < m && j < n) {
            if (tempNums1[i] <= nums2[j]) {
                nums1[k] = tempNums1[i];
                i++;
            } else {
                nums1[k] = nums2[j];
                j++;
            }
            k++;
        }

        // 处理剩余元素
        while (i < m) {
            nums1[k] = tempNums1[i];
            i++;
            k++;
        }

        while (j < n) {
            nums1[k] = nums2[j];
            j++;
            k++;
        }
    }

}