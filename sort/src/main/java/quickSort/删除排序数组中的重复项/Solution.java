package quickSort.删除排序数组中的重复项;

import java.util.Arrays;

class Solution {
/*    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.removeDuplicates(new int[]{1, 1, 2}));
        System.out.println(solution.removeDuplicates(new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}));
        System.out.println(solution.removeDuplicates(new int[]{}));
    }*/

/*    public int removeDuplicates(int[] nums) {
        if (nums.length <= 1) {
            return nums.length;
        }

        // 快慢指针法
        int slow = 0;  // 慢指针指向不重复元素的位置

        for (int fast = 1; fast < nums.length; fast++) {
            // 当快指针遇到不同的元素时
            if (nums[fast] != nums[slow]) {
                slow++;  // 慢指针前移
                nums[slow] = nums[fast];  // 将不重复的元素放到慢指针位置
            }
            // 如果相同，快指针继续前进，慢指针不动
        }

        return slow + 1;  // 返回不重复元素的个数
    }
    public int removeDuplicates2(int[] nums) {
        int[] uniqueNums = Arrays.stream(nums).distinct().toArray();
        System.arraycopy(uniqueNums, 0, nums, 0, uniqueNums.length);
        return uniqueNums.length;
    }*/


    public int removeDuplicates(int[] nums) {
        int length = nums.length;
        if (length < 2){
            return length;
        }
        int j =1 ;
        for (int i = 1; i < length; i++){
            if (nums[i] != nums[j-1]){
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }

    public static void main(String[] args) {

        Solution solution = new Solution();
        System.out.println(solution.removeDuplicates(new int[]{1, 1, 2}));
        System.out.println(solution.removeDuplicates(new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}));

    }


}