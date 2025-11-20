package 前K个高频元素;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        System.out.println(new Solution().topKFrequent(nums, 2));
    }

    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();


        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        ArrayList<ArrayList<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            bucket.add(new ArrayList<>());


        }
        Set<Integer> keySet = map.keySet();
        for (Integer i : keySet) {
            Integer count = map.get(i);
            bucket.get(count).add(i);
        }
        int count = 0;
        int[] ans = new int[k];

        for (int i = nums.length; i > 0; i--) {
            ArrayList<Integer> integers = bucket.get(i);
            if (integers != null && !integers.isEmpty()) {
                for (Integer integer : bucket.get(i)) {
                    ans[count] = integer;
                    count++;
                }
            }
            if (count == k) {
                break;
            }
        }

        return ans;


    }
}