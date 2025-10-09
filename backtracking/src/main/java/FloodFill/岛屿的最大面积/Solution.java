package FloodFill.岛屿的最大面积;

class Solution {
    private static boolean isEdge(int rowIndex, int wideIndex, int row, int wide) {
        return rowIndex < 0 || rowIndex >= row || wideIndex < 0 || wideIndex >= wide;
    }

    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int maxArea = 0;

        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        return dfs(grid, 0, 0, dirs, visited, maxArea, m, n);

    }

    private int dfs(int[][] grid, int rowIndex, int wideIndex, int[][] dirs, boolean[][] visited, int maxArea, int row, int wide) {

        if (isEdge(rowIndex, wideIndex, row, wide)
                || visited[rowIndex][wideIndex] || grid[rowIndex][wideIndex] == 0) {
            return 0;
        }
        visited[rowIndex][wideIndex] = true;


        return 1 + dfs(grid, rowIndex + dirs[0][0], wideIndex + dirs[0][1], dirs, visited, maxArea, row, wide);
    }
}