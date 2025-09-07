package BucketSort.寻找重复数;

import java.util.BitSet;

class Solution {
    public int findDuplicate(int[] nums) {
        BitSet bitSet = new BitSet(nums.length);
        for (int num : nums) {
            if (bitSet.get(num)) {
                return num;
            }
            bitSet.set( num);
        }
        return -1;
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.findDuplicate(new int[]{1,3,4,2,2}));
        System.out.println(solution.findDuplicate(new int[]{3,1,3,4,2}));
    }
}