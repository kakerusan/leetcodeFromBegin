package 双指针.三数之和;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        ArrayList<List<Integer>> lists = new ArrayList<>();
        int len = nums.length;
        if (len < 3) {
            return lists;
        }
        Arrays.sort(nums);
        for (int i = 0; i < len - 2; i++) {
            // 剪枝
            if (nums[i] > 0 ) {
                break;
            }
            //去重
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            // 优化：如果最小的三个数之和大于0，直接跳出
            if (nums[i] + nums[i + 1] + nums[i + 2] > 0) break;

            // 优化：如果当前数与最大的两个数之和还小于0，跳过当前循环
            if (nums[i] + nums[len - 1] + nums[len - 2] < 0) continue;


            left = i + 1;
            right = len - 1;
            while (left < right) {
                if (nums[left] + nums[right] < -nums[i]) {
                    left++;
                } else if (nums[left] + nums[right] > -nums[i]) {
                    right--;
                } else {
                    lists.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    left++;
                    right--;
                }
            }
        }
        return lists;
    }
}