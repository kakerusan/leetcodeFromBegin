package FloodFill.统计封闭岛屿的数目;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] grid = {{0, 0, 0, 0}, {1, 0, 1, 0}, {0, 1, 1, 0}, {0, 0, 0, 0}};
        System.out.println(solution.closedIsland(grid));
        // 修正后的测试数据应该是每行列数一致，例如：
        int[][] grid1 = {{1, 1, 1, 1, 1, 1, 1, 0},
                {1, 0, 0, 0, 0, 1, 1, 0},
                {1, 0, 1, 0, 1, 1, 1, 0},
                {1, 0, 0, 0, 0, 1, 0, 0}}; // 修正为8列
        System.out.println(solution.closedIsland(grid1));
    }
    int m, n;
    int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    int count = 0;public int closedIsland(int[][] grid) {
        if (grid == null || grid.length == 0){
            return 0;
        }
        m = grid.length;
        n = grid[0].length;

        // 先将与边界相连的陆地标记为已访问(水域)
        // 处理第一行和最后一行
        for (int j = 0; j < n; j++) {
            if (grid[0][j] == 0) {
                dfs(grid, 0, j);
            }
            if (grid[m-1][j] == 0) {
                dfs(grid, m-1, j);
            }
        }

        // 处理第一列和最后一列
        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 0) {
                dfs(grid, i, 0);
            }
            if (grid[i][n-1] == 0) {
                dfs(grid, i, n-1);
            }
        }

        // 统计封闭岛屿数量
        count = 0;
        for (int i = 1; i < m-1; i++) {
            for (int j = 1; j < n-1; j++) {
                if (grid[i][j] == 0) {
                    dfs(grid, i, j);
                    count++;
                }
            }
        }

        return count;
    }

    private void dfs(int[][] grid, int i, int j) {
        if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] != 0) {
            return ;
        }
        grid[i][j] = -1;
        for (int[] dir : dirs) {
            dfs(grid, i + dir[0], j + dir[1]);
        }
    }

    private boolean isBorder(int[][] grid, int i, int j) {
        return i == 0 || i == m - 1 || j == 0 || j == n - 1;
    }
}