package FloodFill.飞地的数量;

class Solution {
    private static final int[][] DIRECTIONS = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    private int m, n;

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] grid = {{0, 0, 0, 0}, {1, 0, 1, 0}, {0, 1, 1, 0}, {0, 0, 0, 0}};
        System.out.println(solution.numEnclaves(grid));
    }

    public int numEnclaves(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        m = grid.length;
        n = grid[0].length;
        //遍历边缘
        for (int i = 0; i < m; i++) {
            dfs(grid, i, 0);
        }
        for (int i = 0; i < m; i++) {
            dfs(grid, i, n - 1);
        }
        for (int j = 0; j < n; j++) {
            dfs(grid, 0, j);
        }
        for (int j = 0; j < n; j++) {
            dfs(grid, m - 1, j);
        }
        int ans = 0;
        //收集剩余的岛屿
        for (int i = 0; i < m; i++) {

            if (i == 0 || i == m - 1) {
                continue;
            }
            for (int j = 0; j < n; j++) {
                if (j == 0 || j == n - 1) {
                    continue;
                }
                if (grid[i][j] == 1) {
                    ans++;
                }
            }
        }
        return ans;
    }

    private void dfs(int[][] grid, int i, int j) {
        if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] != 1) {
            return;
        }
        grid[i][j] = 0;
        for (int[] dir : DIRECTIONS) {
            dfs(grid, i + dir[0], j + dir[1]);
        }
    }
}