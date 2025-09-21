package 岛屿数量;

class Solution {
    /**
     * 计算二维网格中的岛屿数量
     * 岛屿由相邻的'1'组成，被水'0'包围
     *
     * @param grid 二维字符数组，'1'表示陆地，'0'表示水
     * @return 岛屿的数量
     */
    public int numIslands(char[][] grid) {
        // 如果网格为空或长度为0，返回0个岛屿
        if (grid == null || grid.length == 0) {
            return 0;
        }

        // 获取网格的行数和列数
        int rows = grid.length;
        int cols = grid[0].length;
        // 初始化岛屿计数器
        int count = 0;

        // 遍历整个网格
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // 如果当前位置是陆地('1')
                if (grid[i][j] == '1') {
                    // 增加岛屿计数
                    count++;
                    // 使用深度优先搜索将与当前陆地相连的所有陆地标记为已访问(设为'0')
                    dfs(grid, i, j);
                }
            }
        }

        // 返回岛屿总数
        return count;
    }



    /**
     * 深度优先搜索，将相连的陆地标记为已访问
     *
     * @param grid 网格数据
     * @param i    当前行索引
     * @param j    当前列索引
     */
    private void dfs(char[][] grid, int i, int j) {
        // 边界检查：如果越界或者当前位置是水('0')，则返回
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') {
            return;
        }

        // 将当前位置标记为已访问(设为'0'，避免重复计算)
        grid[i][j] = '0';

        // 递归访问上、下、左、右四个相邻位置
        dfs(grid, i + 1, j); // 下
        dfs(grid, i - 1, j); // 上
        dfs(grid, i, j + 1); // 右
        dfs(grid, i, j - 1); // 左
    }
}



