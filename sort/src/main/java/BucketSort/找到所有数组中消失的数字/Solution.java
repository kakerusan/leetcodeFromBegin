package BucketSort.找到所有数组中消失的数字;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.findDisappearedNumbers(new int[]{4, 3, 2, 7, 8, 2, 3, 1}));
        System.out.println(solution.findDisappearedNumbers(new int[]{1, 1}));
    }

    public List<Integer> findDisappearedNumbers(int[] nums) {
        BitSet bitSet = new BitSet(nums.length);
        for (int num : nums) {
            bitSet.set(num - 1);
        }
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (!bitSet.get(i)) {
                res.add(i + 1);
            }
        }

        return res;
    }

}