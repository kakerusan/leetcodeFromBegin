package 剪枝.组合总和III;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        List<List<Integer>> lists1 = solution.combinationSum3(3, 7);
        System.out.println(lists1);
        List<List<Integer>> lists = solution.combinationSum3(3, 9);
        System.out.println(lists);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        if (k < 1 || n < 1){
            return null;
        }
        List<List<Integer>> res  = new ArrayList<>();
        ArrayList<Integer> path = new ArrayList<>();
        dfs(k, n, 1, path, res);
        return res;
    }

    private void dfs(int k, int n, int i, ArrayList<Integer> path, List<List<Integer>> res) {
        if (path.size() == k){
            if (n == 0){
                res.add(new ArrayList<>(path));
            }
        }
        for (int j = i; j <= 9; j++) {
            path.add(j);
            dfs(k, n - j, j + 1, path, res);
            path.removeLast();
        }

    }
}