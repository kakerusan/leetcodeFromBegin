package 和为K的子数组;

import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1,1,1};
        System.out.println(new Solution().subarraySum(nums, 2));
        System.out.println(new Solution().subarraySum(nums, 3));

    }
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int sum = 0,ans=0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        for (int num : nums) {
            sum += num;
            Integer orDefault = map.getOrDefault(sum - k, 0);
            ans += orDefault;
            map.merge(sum, 1, Integer::sum);
        }
        return ans;


    }
}