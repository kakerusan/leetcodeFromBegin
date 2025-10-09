package FloodFill.边框着色;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Solution {
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int m = grid.length;
        int n = grid[0].length;
        int originalColor = grid[row][col];

        // 若原始颜色与目标颜色相同，直接返回
        if (originalColor == color) {
            return grid;
        }

        boolean[][] visited = new boolean[m][n];
        Queue<int[]> queue = new LinkedList<>();
        List<int[]> component = new ArrayList<>(); // 存储连通分量的所有点

        queue.offer(new int[]{row, col});
        visited[row][col] = true;
        component.add(new int[]{row, col});

        // 四个方向：上、下、左、右
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // BFS寻找连通分量
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int i = curr[0], j = curr[1];

            for (int[] d : dirs) {
                int ni = i + d[0];
                int nj = j + d[1];
                // 检查相邻格子是否在网格内、颜色是否为原始颜色且未访问
                if (ni >= 0 && ni < m && nj >= 0 && nj < n &&
                        grid[ni][nj] == originalColor && !visited[ni][nj]) {
                    visited[ni][nj] = true;
                    queue.offer(new int[]{ni, nj});
                    component.add(new int[]{ni, nj});
                }
            }
        }

        // 判断每个点是否为边界点并着色
        for (int[] point : component) {
            int i = point[0], j = point[1];
            boolean isBorder = false;

            // 如果在网格边界上，则是边界点
            if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                isBorder = true;
            } else {
                // 检查四个方向是否都有连通分量的点
                for (int[] d : dirs) {
                    int ni = i + d[0];
                    int nj = j + d[1];
                    // 如果相邻点不属于同一连通分量，则当前点是边界点
                    if (!visited[ni][nj]) {
                        isBorder = true;
                        break;
                    }
                }
            }

            if (isBorder) {
                grid[i][j] = color;
            }
        }

        return grid;
    }

}