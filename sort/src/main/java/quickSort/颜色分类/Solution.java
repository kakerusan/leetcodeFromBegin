package quickSort.颜色分类;

import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.sortColors(new int[]{2, 0, 2, 1, 1, 0});
        solution.sortColors(new int[]{2, 0, 1});
    }

    //快速排序做法
   /* public void sortColors(int[] nums) {
        int length = nums.length;
        int left = 0;
        int right = length - 1;
        quickSort(nums, left, right);
        System.out.println(Arrays.toString(nums));
    }

    private void quickSort(int[] nums, int left, int right) {
        if (left >= right){
            return;
        }

        int randomIndex = left + (int)(Math.random() * (right - left + 1));
        swap(nums, randomIndex, left);
        int lt = left;
        int gt = right + 1;
        int i = left + 1;
        int poivte = nums[left];
        while (i < gt) {
            if (nums[i] < poivte) {
                lt++;
                swap(nums, i, lt);
                i++;
            }else if (nums[i] == poivte){
                i++;
            }else {
                gt--;
                swap(nums, i, gt);
            }
        }
        swap(nums, left, lt);
        quickSort(nums, left, lt - 1);
        quickSort(nums, gt, right);
    }


    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.sortColors(new int[]{2,0,2,1,1,0});
        solution.sortColors(new int[]{2,0,1});
    }
*/
    public void sortColors(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int i = 0;
        while (i <= right) {
            switch (nums[i]) {
                case 0: {
                    swap(nums, left, i);
                    left++;
                    i++;
                    break;
                }
                case 2: {
                    swap(nums, right, i);
                    right--;
                    break;
                }
                default:
                    i++;
                    break;
            }
        }

        System.out.println(Arrays.toString(nums));
    }

    private void swap(int[] nums, int index1, int index2) {
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }

    //官方解法
    public void sortColors2(int[] nums) {
        int n = nums.length;
        int ptr = 0;
        for (int i = 0; i < n; ++i) {
            if (nums[i] == 0) {
                int temp = nums[i];
                nums[i] = nums[ptr];
                nums[ptr] = temp;
                ++ptr;
            }
        }
        for (int i = ptr; i < n; ++i) {
            if (nums[i] == 1) {
                int temp = nums[i];
                nums[i] = nums[ptr];
                nums[ptr] = temp;
                ++ptr;
            }
        }
    }


}