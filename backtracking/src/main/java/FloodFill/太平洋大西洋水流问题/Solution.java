package FloodFill.太平洋大西洋水流问题;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    private final int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private int m, n;
    private int[][] heights;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0) return result;

        m = heights.length;
        n = heights[0].length;
        this.heights = heights;

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        // 从太平洋边界开始搜索
        for (int i = 0; i < m; i++) dfs(i, 0, pacific, Integer.MIN_VALUE);
        for (int j = 0; j < n; j++) dfs(0, j, pacific, Integer.MIN_VALUE);

        // 从大西洋边界开始搜索
        for (int i = 0; i < m; i++) dfs(i, n-1, atlantic, Integer.MIN_VALUE);
        for (int j = 0; j < n; j++) dfs(m-1, j, atlantic, Integer.MIN_VALUE);

        // 收集同时能流向两个海洋的单元格
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }
        return result;
    }

    private void dfs(int i, int j, boolean[][] visited, int prevHeight) {
        // 边界检查和访问条件判断
        if (i < 0 || i >= m || j < 0 || j >= n || visited[i][j] || heights[i][j] < prevHeight) {
            return;
        }

        visited[i][j] = true;
        // 向四个方向递归搜索
        for (int[] dir : dirs) {
            dfs(i + dir[0], j + dir[1], visited, heights[i][j]);
        }
    }

    // 测试示例
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] heights = {
                {1, 2, 2, 3, 5},
                {3, 2, 3, 4, 4},
                {2, 4, 5, 3, 1},
                {6, 7, 1, 4, 5},
                {5, 1, 1, 2, 4}
        };
        System.out.println(solution.pacificAtlantic(heights));
        // 输出: [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
    }
}