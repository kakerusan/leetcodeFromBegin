package 多数元素;

import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5
                , 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};
//        System.out.println(new Solution().majorityElement(nums));
        /*   System.out.println(new Solution().majorityElement(new int[]{1}));*/
        System.out.println(new Solution().majorityElement(new int[]{1, 2, 1}));

    }

    public int majorityElement(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int minCount = n / 2;
        HashMap<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            int count = countMap.getOrDefault(num, 0) + 1;
            if (count > minCount) {
                return num;
            }
            countMap.put(num, count);
        }
        return -1;

    }
}

class Solution2 {
    public int majorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
class Solution3 {
    public int majorityElement(int[] nums) {
       int winner = -1;
       int count = 0;
        for (int num : nums) {
            if (count==0){
                winner=num;
            }
            count += (num==winner)? 1:-1;
        }
        return winner;
    }
}