package N皇后;

import java.util.ArrayList;
import java.util.List;

class Solution {
    private static ArrayList<String> getQueens(int[] queens, int n) {
        ArrayList<String> cur = new ArrayList<>();
        for (int queen : queens) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.repeat('.', n);
            stringBuilder.replace(queen, queen + 1, "Q");
            cur.add(stringBuilder.toString());
        }
        return cur;
    }

    public List<List<String>> solveNQueens(int n) {
        if (n == 0) return List.of();
        int[] queens = new int[n];
        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2 * n + 1];
        boolean[] diag2 = new boolean[2 * n + 1];
        List<List<String>> ans = new ArrayList<>();
        dfs(0, queens, col, diag1, diag2, ans);
        return ans;


    }

    private void dfs(int r, int[] queens, boolean[] col, boolean[] diag1, boolean[] diag2, List<List<String>> ans) {
        int n = queens.length;
        if (r == n) {
            ArrayList<String> cur = getQueens(queens, n);
            ans.add(cur);
        }
        //尝试从第i列开始遍历
        for (int i = 0; i < n; i++) {
            int rc = r-i + n - 1;
            if (!col[i] && !diag1[ i + r] && !diag2[rc]) {
                queens[r] = i;
                col[i] = diag1[i + r] = diag2[rc] = true;
                dfs(r+1, queens, col, diag1, diag2, ans);
                col[i] = diag1[ i + r] = diag2[rc] = false;
            }
        }

    }
}