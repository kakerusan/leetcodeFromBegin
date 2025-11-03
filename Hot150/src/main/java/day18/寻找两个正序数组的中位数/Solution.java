package day18.寻找两个正序数组的中位数;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] temp = new int[m + n];
        int i = 0, j = 0, k = 0;
        // 合并两个有序数组
        while (i < m && j < n) {
            // 选择较小的元素
            if (nums1[i] < nums2[j]) {
                temp[k++] = nums1[i++];
            }
            else {
                temp[k++] = nums2[j++];
            }
        }
        while (i < m) {
            temp[k++] = nums1[i++];
        }
        while (j < n) {
            temp[k++] = nums2[j++];
        }

        // 返回中位数
        if ((m + n) % 2 == 0) {
            return (temp[(m + n) / 2] + temp[(m + n) / 2 - 1]) / 2.0;
        }else {
            return temp[(m + n) / 2];
        }

    }
}
class Solution2 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // 确保nums1是较短的数组，优化性能
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int left = 0, right = m;

        while (left <= right) {
            // 在nums1中的分割点
            int partition1 = (left + right) / 2;
            // 在nums2中的分割点，确保左半部分总数等于右半部分或比右半部分多1
            int partition2 = (m + n + 1) / 2 - partition1;

            // 获取分割点附近的元素
            int maxLeft1 = (partition1 == 0) ? Integer.MIN_VALUE : nums1[partition1 - 1];
            int minRight1 = (partition1 == m) ? Integer.MAX_VALUE : nums1[partition1];

            int maxLeft2 = (partition2 == 0) ? Integer.MIN_VALUE : nums2[partition2 - 1];
            int minRight2 = (partition2 == n) ? Integer.MAX_VALUE : nums2[partition2];

            // 检查是否找到了正确的分割点
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
                // 找到了正确的分割点
                if ((m + n) % 2 == 0) {
                    // 偶数个元素，返回中间两个数的平均值
                    return (Math.max(maxLeft1, maxLeft2) + Math.min(minRight1, minRight2)) / 2.0;
                } else {
                    // 奇数个元素，返回左半部分的最大值
                    return Math.max(maxLeft1, maxLeft2);
                }
            } else if (maxLeft1 > minRight2) {
                // nums1的左半部分太大，需要向左移动
                right = partition1 - 1;
            } else {
                // nums1的左半部分太小，需要向右移动
                left = partition1 + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted");
    }




}