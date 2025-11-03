package day6.生命游戏;

class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;
        //计算cell的状态,十位表示周围为1的个数，个位表示当前的状态
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                computeState(board, i, j);
            }
        }

        // 状态更新
        // Any live cell with fewer than two live neighbors dies as if caused by under-population.
        // Any live cell with two or three live neighbors lives on to the next generation.
        // Any live cell with more than three live neighbors dies, as if by over-population.
        // Any dead cell with exactly three live neighbors becomes a live cell, as if by reproduction.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int ones = board[i][j] % 10;
                int tens = (board[i][j] / 10) % 10;
                if (ones == 1) {
                    if (tens < 2 || tens > 3)
                        board[i][j] = 0;
                    if (tens == 2 || tens == 3)
                        board[i][j] = 1;
                } else {
                    if (tens == 3)
                        board[i][j] = 1;
                    else
                        board[i][j] = 0;
                }
            }
        }

    }

    private void computeState(int[][] matrix, int i, int j) {
        int m = matrix.length;
        int n = matrix[0].length;
        //左上
        int x = i - 1;
        int y = j - 1;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
        //右上
        x = i - 1;
        y = j + 1;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
        //左
        x = i;
        y = j - 1;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
        //右
        x = i;
        y = j + 1;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
        //上
        x = i - 1;
        y = j;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
        //下
        x = i + 1;
        y = j;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
        //左下
        x = i + 1;
        y = j - 1;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
        //右下
        x = i + 1;
        y = j + 1;
        if (x >= 0 && x < m && y >= 0 && y < n)
            matrix[i][j] += matrix[x][y] % 10 * 10;
    }
}