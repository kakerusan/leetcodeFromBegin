package 杨辉三角;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        List<List<Integer>> generate = solution.generate(5);
        for (List<Integer> integers : generate) {
            for (Integer integer : integers) {
                System.out.print(integer+" ");
            }
            System.out.println();
        }
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        ArrayList<Integer> integers = new ArrayList<>();
        integers.add(1);
        res.add(integers);
        for (int i = 1; i < numRows; i++) {
            integers =new ArrayList<>();
            integers.add(1);
            List<Integer> last = res.getLast();
            for (int j = 1; j < i; j++) {
                integers.add(last.get(j-1)+last.get(j));

            }
            integers.add(1);
            res.add(integers);
        }
        return res;

    }
}