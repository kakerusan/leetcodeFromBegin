package day1.多数元素;

class Solution {
    /*public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
            if (countMap.get(num) > nums.length / 2) {
                return num;
            }
        }
        return -1;
    }*/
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
        /*
        投票算法
          1. 假设众数出现的次数超过 n/2，那么它出现的次数比其他数出现的次数多。
          2. 假设众数出现的次数少于 n/2，那么它出现的次数比其他数出现的次数少。
          3. 遍历数组，如果当前数等于当前众数，则计数器加 1，否则减 1。
          4. 遍历结束后，candidate 即为众数。

         */
    public int majorityElement2(int[] nums) {
        int candidate = nums[0], count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
                if (count == 0) candidate = nums[i + 1];
            }
        }
        return candidate;

    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.majorityElement2(new int[]{2, 2, 1, 1, 1, 2, 2}));
    }

}