package FloodFill.被围绕的区域;

class Solution {
    public void solve(char[][] board) {
        //思路：将边缘的O节点所在的连通分量全部改成#，再更改数组中所有的O，最后将#改回O
        //就是检测出与0节点相连接的联通分量，标记出来，那么剩下的就是没有与边界联通的0，这些0可以改成 X
        //这里用dfs实现

        //1.将边缘O全部修改为#
        int row = board.length;
        int col = board[0].length;
        int[][] dirs = new int[][]{{-1,0},{1,0},{0,1},{0,-1}};
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                boolean isEdge = (i == 0 || i == row - 1 || j == 0 || j == col - 1);
                if(isEdge && board[i][j] == 'O') {
                    //board[i][j] = '#';
                    dfs(board, i, j, dirs);//递归遍历节点，将同一个连通分量的节点全部从O改为#
                }
            }
        }

        //2.将所有O改为X
        //3.将所有#改为O 可以合并在同一次遍历中
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                if(board[i][j] == 'O') board[i][j] = 'X';
                if(board[i][j] == '#') board[i][j] = 'O';
            }
        }

        //原数组修改
    }

    public void dfs(char[][] board, int i, int j, int[][] dirs) {
        board[i][j] = '#';
        for(int[] dir : dirs) {
            int r = i + dir[0];
            int c = j + dir[1];
            if(r >= 0 && r < board.length && c >= 0 && c < board[0].length && board[r][c] == 'O') {
                //board[r][c] = '#';
                dfs(board, r, c, dirs);
            }
        }
    }
}
