package day22.三角形最小路径和;

import java.util.List;

class Solution {

    public  int minimumTotal(List<List<Integer>> triangle) {
        List<Integer> last = triangle.getLast();
        int n = last.size();
        int[] dp = new int[n + 1];
        for (int i = 0; i < last.size(); i++) {
            dp[i] = last.get(i);
        }
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j < triangle.get(i).size(); j++) {
                dp[j] = Math.min(dp[j], dp[j + 1]) + triangle.get(i).get(j);

            }
            dp[triangle.get(i).size()] = Integer.MAX_VALUE;
        }
        return dp[0];



    }
}
class Solution2 {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n ];
        List<Integer> last = triangle.getLast();
        for (int i = 0; i < n; i++) {
            dp[i] = last.get(i);
        }
        dfs(triangle, dp,n-2);
        return dp[0];

    }

    private void dfs(List<List<Integer>> triangle, int[] dp, int level) {
        if (level < 0) return;
        List<Integer> integers = triangle.get(level);
        for (int i = 0; i < integers.size(); i++) {
            dp[i] = Math.min(dp[i], dp[i + 1]) + integers.get(i);
        }
        dfs(triangle, dp, level - 1);
    }
}