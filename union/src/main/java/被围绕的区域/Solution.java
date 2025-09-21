package 被围绕的区域;

class Solution {
    // 定义四个方向：上、右、下、左
    int[] dx = new int[]{-1, 0, 1, 0};
    int[] dy = new int[]{0, 1, 0, -1};

    public void solve(char[][] board) {
        if (board == null || board.length == 0){
            return;
        }

        int m = board.length;
        int n = board[0].length;

        // 从四条边界开始进行DFS
        // 第一行和最后一行
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0);
            }
            if (board[i][n-1] == 'O') {
                dfs(board, i, n-1);
            }
        }

        // 第一列和最后一列
        for (int j = 0; j < n; j++) {
            if (board[0][j] == 'O') {
                dfs(board, 0, j);
            }
            if (board[m-1][j] == 'O') {
                dfs(board, m-1, j);
            }
        }

        // 处理结果：将标记的改为'O'，未标记的'O'改为'X'
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }

    // 基于dx,dy数组的DFS实现
    private void dfs(char[][] board, int x, int y) {
        // 边界检查和条件检查
        if (x < 0 || x >= board.length || y < 0 || y >= board[0].length || board[x][y] != 'O') {
            return;
        }

        // 标记当前节点为已访问
        board[x][y] = '#';

        // 遍历四个方向
        for (int i = 0; i < 4; i++) {
            // 使用dx,dy数组计算新的坐标
            int newX = x + dx[i];
            int newY = y + dy[i];

            // 递归访问相邻节点
            dfs(board, newX, newY);
        }
    }
}