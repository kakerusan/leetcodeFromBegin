package quickSort;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        QuickSort quickSort = new QuickSort();
        System.out.println(Arrays.toString(quickSort.sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(quickSort.sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }

    public int[] sortArray(int[] nums) {
        if (nums.length == 0) {
            return nums;
        }
        quickSort(nums, 0, nums.length - 1);
        return nums;

    }

    private void quickSort(int[] nums, int lt, int right) {
        if (lt >= right) {
            return;
        }
        int p = partition(nums, lt, right);
        quickSort(nums, lt, p - 1);
        quickSort(nums, p + 1, right);
    }

    private int partition(int[] nums, int lt, int right) {
        int pivot = nums[lt];
        int leftPos = lt;  // 记录pivot的初始位置

        // 将小于等于pivot的元素移到左边
        for (int i = lt + 1; i <= right; i++) {
            if (nums[i] <= pivot) {
                leftPos++;              // 先移动位置指针
                swap(nums, leftPos, i); // 再交换元素
            }
        }

        // 将pivot放到分割点
        swap(nums, lt, leftPos);
        return leftPos;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
