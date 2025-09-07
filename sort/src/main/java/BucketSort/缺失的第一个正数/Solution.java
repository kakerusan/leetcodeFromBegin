package BucketSort.缺失的第一个正数;

class Solution {

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.firstMissingPositive(new int[]{100000, 3, 4000, 2, 15, 1, 99999}));
    }

    /**
     * 用索引表示数字：索引 i 表示数字 i+1
     * 用符号表示存在性：负号表示该数字存在，正号表示不存在
     * 原地哈希：不需要额外空间，直接利用原数组作为哈希表
     * @param nums
     * @return
     */
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // 第一步：将所有非正数和大于n的数替换为 n+1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }
        // 第二步：使用数组本身作为哈希表标记数字的存在
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                nums[num - 1] = -Math.abs(nums[num - 1]);
            }
        }

        // 第三步：找到第一个正数的位置
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        // 如果前n个正整数都存在，则返回 n+1
        return n + 1;
    }
}