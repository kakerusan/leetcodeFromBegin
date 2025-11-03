package day6.存在重复元素II;

import java.util.LinkedHashSet;

class Solution {
    //暴力解法 失败
    public boolean containsNearbyDuplicate1(int[] nums, int k) {
        int left = 0;
        for (int right = 1; right < nums.length; right++) {
            if (right - left > k) {
                left++;
            }
            for (int i = left; i < right; i++) {
                if (nums[i] == nums[right]) {
                    return true;
                }
            }
        }
        return false;
    }
    //滑动窗口
    public boolean containsNearbyDuplicate(int[] nums, int k) {
              LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
            if (set.size() > k) {
                set.remove(nums[i - k]);
            }
        }
        return false;
    }




    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3));
        System.out.println(s.containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1));
        System.out.println(s.containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2));
    }
}