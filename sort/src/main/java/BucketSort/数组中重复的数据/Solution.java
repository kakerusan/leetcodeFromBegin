package BucketSort.数组中重复的数据;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        BitSet bitSet = new BitSet(nums.length);
        ArrayList<Integer> result = new ArrayList<>();
        for (int num : nums) {
            if (bitSet.get(num)){
                result.add(num);
            }else
                bitSet.set(num);
        }
        return result;
    }

    /**
     * 官方解答
     * @param nums
     * @return
     */
    public List<Integer> findDuplicates2(int[] nums) {
        int[] ints = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            ints[nums[i]]++;
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i < ints.length; i++) {
            if (ints[i] == 2){
                list.add(i);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.findDuplicates(new int[]{4,3,2,7,8,2,3,1}));
        System.out.println(solution.findDuplicates(new int[]{1,1,2}));
    }
}