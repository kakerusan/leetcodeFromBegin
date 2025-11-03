package day7.汇总区间;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().summaryRanges(new int[]{0, 1, 2, 4, 5, 7}));
        System.out.println(new Solution().summaryRanges(new int[]{0, 2, 3, 4, 6, 8, 9}));
    }
    public List<String> summaryRanges(int[] nums) {
        int start = 0;
        int end = 0;
        List<String> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            if (i == nums.length - 1 || nums[i] + 1 != nums[i + 1]) {
                end = i;
                stringBuilder.append(nums[start]);
                if (start != end) {
                    stringBuilder.append("->");
                    stringBuilder.append(nums[end]);
                }
                start = i + 1;
            }
            if (!stringBuilder.isEmpty())
                res.add(stringBuilder.toString());
        }
        return res;
    }
}