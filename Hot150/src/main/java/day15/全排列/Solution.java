package day15.全排列;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int len = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        if (len == 0) {
            return res;
        }
        boolean[] used = new boolean[len];
        ArrayList<Integer> path = new ArrayList<>();
        DFS(nums, len, 0, path, res, used);
        return res;


    }

    private void DFS(int[] nums, int len, int i, ArrayList<Integer> path, List<List<Integer>> res, boolean[] used) {
        if (i == len) {
            res.add(new ArrayList<>(path));
        }
        for (int j = 0; j < len; j++) {
            if (!used[j]) {
                path.add(nums[j]);
                used[j] = true;
                DFS(nums, len, i + 1, path, res, used);
                path.removeLast();
                used[j] = false;
            }
        }
    }
}