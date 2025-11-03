package day15.组合;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>>  res = new ArrayList<>();
        ArrayList<Integer> path = new ArrayList<>();
        dfs(n, k, 1, path, res);
        return res;
    }

    private void dfs(int n, int k, int i, ArrayList<Integer> path, List<List<Integer>> res) {
        if (path.size() == k){
            res.add(new ArrayList<>(path));
        }
        for (int j = i; j <= n; j++) {
            path.add(j);
            dfs(n, k, j + 1, path, res);
            path.removeLast();
        }

    }
}