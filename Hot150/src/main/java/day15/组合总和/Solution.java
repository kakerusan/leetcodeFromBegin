package day15.组合总和;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int len = candidates.length;
        List<List<Integer>> res = new ArrayList<>();
        if (len == 0) {
            return res;
        }
        ArrayList<Integer> path = new ArrayList<>();
        dfs(candidates, 0, len, target, path, res);
        return res;

    }

    private void dfs(int[] candidates, int i, int len, int target, ArrayList<Integer> path, List<List<Integer>> res) {
    if (target < 0){
        return;
    }
    if (target == 0){
        res.add(new ArrayList<>(path));
    }
    for (int j = i; j < len; j++) {
        path.add(candidates[j]);
        dfs(candidates, j, len, target - candidates[j], path, res);
        path.removeLast();
    }
    }
}
