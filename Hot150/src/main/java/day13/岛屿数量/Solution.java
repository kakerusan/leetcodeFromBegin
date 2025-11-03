package day13.岛屿数量;

class Solution {
    final int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    int m, n;
    boolean[][] visited;
    public int numIslands(char[][] grid) {
        m = grid.length;
        n = grid[0].length;
        visited = new boolean[m][n];
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && grid[i][j] == '1') {
                    ans++;
                    dfs(grid, i, j);
                }
            }
        }
        return ans;
    }

    private void dfs(char[][] grid, int i, int i1) {
        if (i < 0 || i >= m || i1 < 0 || i1 >= n ||
                grid[i][i1] == '0' || visited[i][i1]) {
            return;
        }
        visited[i][i1] = true;
        for (int[] dir : dirs) {
            dfs(grid, i + dir[0], i1 + dir[1]);
        }

    }
}