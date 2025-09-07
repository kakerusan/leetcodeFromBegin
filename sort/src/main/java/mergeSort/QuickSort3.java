package mergeSort;

import java.util.Arrays;
import java.util.Random;

public class QuickSort3 {


    private static final Random RANDOM = new Random();
    public int[] sortArray(int[] nums) {
        int len = nums.length;
        quickSort(nums, 0, len - 1);
        return nums;
    }

    private void quickSort(int[] nums, int left, int right) {
        if (left >= right){
            return;
        }
        int randomIndex = left + RANDOM.nextInt(right - left + 1);

        //把随机到的这个基准元素放前头
        swap(nums, randomIndex, left);

        //循环不变量 分了三个组
        // all in [left + 1, lt] < pivot
        // all in [lt + 1, i) = pivot]
        // all in [gt, right] > pivot
        //当i == gt，则说明当前元素应该在 [lt + 1, gt) 中
        //将当前元素与lt+1位置交换
        int pivot = nums[left];
        int lt = left;
        int i = left + 1;
        int gt = right + 1;
        while (i < gt) {
            if (nums[i] < pivot) {
                lt++;
                swap(nums, i, lt);
                i++;
            }else if (nums[i] == pivot) {
                i++;
            }
            else {
                gt--;
                swap(nums, i, gt);
            }

        }
        swap(nums, left, lt);
        // 注意这里，大大减少了分治的区间，区间 [lt, gt - 1] 不必递归求解
        quickSort(nums, left, lt - 1);
        quickSort(nums, gt, right);


    }
    private void swap(int[] nums, int index1, int index2) {
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }


   /* private void quickSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int randomIndex = left + RANDOM.nextInt(right - left + 1);
        swap(nums, randomIndex, left);
        // 循环不变量 分了三个组
        // all in [left + 1, lt] < pivot
        // all in [lt + 1, i) = pivot
        // all in [gt, right] > pivot

        int pivot = nums[left];
        int lt = left;
        int gt = right + 1;

        int i = left + 1;
        while (i < gt) {
            if (nums[i] < pivot) {
                lt++;
                swap(nums, i, lt);
                i++;
            } else if (nums[i] == pivot) {
                i++;
            } else {
                gt--;
                swap(nums, i, gt);
            }
        }
        swap(nums, left, lt);
        // 注意这里，大大减少了分治的区间，区间 [lt, gt - 1] 不必递归求解
        quickSort(nums, left, lt - 1);
        quickSort(nums, gt, right);
    }


    *//**
     * @param nums
     * @param left
     * @param right
     *//*
    private void insertSort(int[] nums, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            if (nums[i - 1] <= nums[i]) {
                continue;
            }
            int temp = nums[i];
            int j = i;
            while (j > left && nums[j - 1] > temp) {
                // 后移一位
                nums[j] = nums[j - 1];
                j--;
            }
            nums[j] = temp;
        }
    }

    private void swap(int[] nums, int index1, int index2) {
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }*/
    public static void main(String[] args) {

        QuickSort3 quickSort3 = new QuickSort3();
        int[] nums3 = {2,1,2,2,2,2,3,3} ;
        quickSort3.sortArray(nums3);
        System.out.println(Arrays.toString(nums3));
        int[] nums = {5, 2, 6, 1};
        quickSort3.sortArray(nums);
        System.out.println(Arrays.toString(nums));
        int[] nums1 = {5, 1, 1, 2, 0, 0};
        quickSort3.sortArray(nums1);
        System.out.println(Arrays.toString(nums1));
    }
}
