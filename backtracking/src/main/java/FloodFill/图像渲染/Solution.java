package FloodFill.图像渲染;

import java.util.LinkedList;

public class Solution {

    private static final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    private int rows;
    private int cols;
    private int[][] image;

  public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int oldColor = image[sr][sc];
        if (oldColor == newColor) {
            return image;
        }
        this.rows = image.length;
        this.cols = image[0].length;
        this.image = image;
        dfs(sr, sc, oldColor, newColor);
        return image;

    }

    private void dfs(int sr, int sc, int oldColor, int newColor) {
        image[sr][sc] = newColor;
        for (int[] direction : DIRECTIONS) {
            int newRow = sr + direction[0];
            int newCol = sc + direction[1];
            if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && image[newRow][newCol] == oldColor) {
                dfs(newRow, newCol, oldColor, newColor);
            }
        }
    }
    public int[][] floodFill1(int[][] image, int sr, int sc, int newColor) {
        int originalColor = image[sr][sc];
        if (originalColor == newColor) {
            return image;
        }
        this.rows = image.length;
        this.cols = image[0].length;
        boolean[][] visited = new boolean[rows][cols];
        LinkedList<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{sr, sc});
        visited[sr][sc] = true;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            image[cell[0]][cell[1]] = newColor;
            for (int[] direction : DIRECTIONS) {
                //处理上下左右四个方向上的相邻像素
                int newRow = cell[0] + direction[0];
                int newCol = cell[1] + direction[1];
                if (newRow >= 0 && newRow < rows
                        && newCol >= 0 && newCol < cols
                        && image[newRow][newCol] == originalColor && !visited[newRow][newCol]) {
                    queue.offer(new int[]{newRow, newCol});
                    visited[newRow][newCol] = true;
                }
            }
        }
        return image;
    }
}
