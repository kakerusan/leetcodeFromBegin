package day13.被围绕的区域;

class Solution {
    public static void main(String[] args) {

    }
    private int m,n;
    private final int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
    public void solve(char[][] board) {
        if (board == null || board.length == 0){
            return;
        }
        m = board.length;
        n = board[0].length;
        for (int i = 0; i < m; i++) {
            dfs(board,i,0);
        }
        for (int i = 0; i < m; i++) {
            dfs(board,i,n-1);
        }

        for (int j = 0; j < n; j++) {
            dfs(board,0,j);
        }
        for (int j = 0; j < n; j++) {
            dfs(board,m-1,j);
        }


        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'A'){
                    board[i][j] = 'O';
                }
                else if (board[i][j] == 'O'){
                    board[i][j] = 'X';
                }
            }
        }
    }


    private void dfs(char[][] board, int i, int j) {
        if (i < 0 || i >= m || j < 0 || j >= n){
            return;
        }

        if (board[i][j] != 'O'){
            return;
        }

        board[i][j] = 'A';

        for (int[] dir : dirs) {
            dfs(board,i + dir[0],j + dir[1]);
        }
    }


}