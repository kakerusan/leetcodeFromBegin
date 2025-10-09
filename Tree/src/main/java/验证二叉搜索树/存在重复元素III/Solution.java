package 验证二叉搜索树.存在重复元素III;

import java.util.TreeSet;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {

      /*  int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n && j <= i + indexDiff; j++) {
                if (Math.abs(nums[i] - nums[j]) <= valueDiff) {
                    return true;
                }
            }
        }
        return false;*/

        TreeSet<Long> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            // 检查窗口中是否存在满足条件的元素
            Long floor = window.floor((long) nums[i] + valueDiff);
            Long ceil = window.ceiling((long) nums[i] - valueDiff);

            if ((floor != null && floor >= nums[i]) ||
                    (ceil != null && ceil <= nums[i])) {
                return true;
            }

            // 将当前元素加入窗口
            window.add((long) nums[i]);

            // 维护窗口大小不超过 indexDiff
            if (i >= indexDiff) {
                window.remove((long) nums[i - indexDiff]);
            }
        }

        return false;


    }
}