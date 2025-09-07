package 双指针.最接近的三数之和;

import java.util.Arrays;

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int len = nums.length;
        int ans = nums[0] + nums[1] + nums[2];
        int left = 0;
        int right = len - 1;
        for (int i = 0; i < len - 2; i++) {


            // 最小可能值剪枝
            int minSum = nums[i] + nums[i + 1] + nums[i + 2];
            if (minSum > target) {
                ans = compare(ans, minSum, target) ;
                break;
            }

            // 最大可能值剪枝
            int maxSum = nums[i] + nums[len - 2] + nums[len - 1];
            if (maxSum < target) {
                ans = compare(ans, maxSum, target);
                continue;
            }


            left = i + 1;
            right = len - 1;
            while (left < right) {
                boolean b = nums[left] + nums[right] > target - nums[i];
                if (nums[left] + nums[right] == target - nums[i]){
                    return target;
                }
                ans = compare(ans, nums[i] + nums[left] + nums[right], target);
                if (!b) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return ans;

    }

    private int compare(int a, int b, int target) {
        return Math.abs(a - target) > Math.abs(b - target) ? b : a;
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.threeSumClosest(new int[]{-1, 2, 1, -4}, 1));
        System.out.println(solution.threeSumClosest(new int[]{0, 2, 1, -3}, 1));
        System.out.println(solution.threeSumClosest(new int[]{1, 1, 1, 0}, -100));
    }
}