package 三数之和;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        if (n < 3)
            return null;

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < n ; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i]>0){
                break;
            }
            int left = i+1, right = n - 1;
            while (left<right){
                int sum = nums[i]+nums[left]+nums[right];
                if (sum==0 ){
                    ans.add(List.of(nums[i],nums[left],nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    left++;
                    right--;
                }
                else if (sum<0){
                    left++;
                }else {
                    right--;
                }

            }



        }
        return ans;

    }
}