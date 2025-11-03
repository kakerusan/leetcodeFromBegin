package day15.单词搜索;


class Solution {
    int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    int m;
    int n;

    public static void main(String[] args) {
        char[][] board = new char[][]{{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        String word = "ABCCED";
        System.out.println(new Solution().exist(board, word));
    }

    public boolean exist(char[][] board, String word) {
        m = board.length;
        n = board[0].length;
        // 需要遍历所有可能的起始点
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] != word.charAt(0)) {
                    continue;
                }
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int row, int col, int index) {
        if (isEdge(row, col) || board[row][col] != word.charAt(index)) {
            return false;
        }
        if (index == word.length() - 1) {
            return true;
        }
        char temp = board[row][col];
        board[row][col] = ' ';
        boolean res = false;
        for (int[] dir : dirs) {
            if (dfs(board, word, row + dir[0], col + dir[1], index + 1)) {
                res = true;
                break;
            }
        }
        board[row][col] = temp;
        return res;

    }

    private boolean isEdge(int row, int col) {
        return row < 0 || row >= m || col < 0 || col >= n;
    }
}
class Solution2 {
    private final int[][] DIRS = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public boolean exist(char[][] board, String word) {
        // 优化：检查字符频次，提前返回
        int[] cnt = new int[128];
        for (char[] chars : board) {
            for (char aChar : chars) {
                cnt[aChar]++;
            }
        }
        char[] wordCharArray = word.toCharArray();
        int[] cntWord = new int[128];
        for (char c : wordCharArray) {
            cntWord[c]++;
            if (cnt[c] < cntWord[c]) {
                return false;
            }
        }

        // 遍历所有可能的起始点
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(i, j, board, 0, wordCharArray)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int i, int j, char[][] board, int k, char[] word) {
        // 检查当前位置字符是否匹配
        if (board[i][j] != word[k]) {
            return false;
        }
        // 如果已经匹配到最后一个字符，返回成功
        if (k == word.length - 1) {
            return true;
        }

        // 标记当前位置已访问
        char temp = board[i][j];
        board[i][j] = 0;

        // 向四个方向探索
        for (int[] d : DIRS) {
            int x = i + d[0];
            int y = j + d[1];
            // 检查边界
            if (0 <= x && x < board.length && 0 <= y && y < board[0].length) {
                if (dfs(x, y, board, k + 1, word)) {
                    board[i][j] = temp; // 回溯恢复
                    return true;
                }
            }
        }

        // 回溯恢复
        board[i][j] = temp;
        return false;
    }
}
