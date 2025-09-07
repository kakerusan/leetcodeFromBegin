package BucketSort.缺失数字;

import java.util.HashMap;
import java.util.HashSet;

class Solution {
    public int missingNumber(int[] nums) {

        HashSet<Integer> integers = new HashSet<>();
        for (int num : nums) {
            integers.add(num);
        }
        for (int i = 0; i <= nums.length; i++) {
            if (!integers.contains(i)) {
                return i;
            }
        }

        return -1;
    }

}