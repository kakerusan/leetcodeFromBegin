package FloodFill.单词搜索;

class Solution {
    public static void main(String[] args) {

        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        System.out.println(new Solution().exist(board, "ABCCED"));
        System.out.println(new Solution().exist(board, "SEE"));
        System.out.println(new Solution().exist(board, "ABCB"));
    }
    private static final int[][] DIRECTIONS = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    private int m;
    private int n;
    public boolean exist(char[][] board, String word) {
        m = board.length;
        n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int i , int j, int index) {
        if (i < 0 || i >= m || j < 0 || j >= n || board[i][j] != word.charAt(index)) {
            return false;
        }
        // 当前位置的字符匹配成功
        if (index == word.length() - 1) {
            return true;
        }
        // 标记当前位置已访问
        char temp = board[i][j];
        board[i][j] = ' ';

        // 向四个方向探索
        for (int[] direction : DIRECTIONS) {
            if (dfs(board, word, i + direction[0], j + direction[1], index + 1)) {
                board[i][j] = temp; // 回溯前恢复状态
                return true;
            }
        }
        board[i][j] = temp;
       return false;

    }
}