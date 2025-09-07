package selectionSort.移动0;

class Solution {
    public void moveZeroes(int[] nums) {
        // 使用双指针技术
        // left指针指向下一个非零元素应该放置的位置
        // right指针遍历数组
        int left = 0;

        // 第一步：将所有非零元素移到前面
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                nums[left] = nums[right];
                left++;
            }
        }

        // 第二步：将剩余位置填充为0
        while (left < nums.length) {
            nums[left] = 0;
            left++;
        }
    }

}