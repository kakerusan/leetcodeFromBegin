package day5.有效的数独;

import java.util.HashSet;

class Solution {
    public static void main(String[] args) {
        new Solution().isValidSudoku(new char[][]{});
    }

    public boolean isValidSudoku(char[][] board) {
        int m, n;
        m = board.length;
        n = board[0].length;
        if (m != 9 || n != 9) {
            return false;
        }
        HashSet<String> set = new HashSet<>();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c != '.') {
                    if (!set.add(c + "in row" + i)
                            || !set.add(c + "in column" + j)
                            || !set.add(c + "in block" + i / 3 + "-" + j / 3)) {
                        return false;
                    }
                }
            }

        }
        return true;
    }

    public boolean isValidSudoku2(char[][] board) {
        int[][] rows = new int[9][9];
        int[][] columns = new int[9][9];
        int[][][] blocks = new int[3][3][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c != '.') {
                    int num = c - '0' - 1;
                    rows[i][num]++;
                    columns[j][num]++;
                    blocks[i / 3][j / 3][num]++;
                    if (rows[i][num] > 1 || columns[j][num] > 1
                            || blocks[i / 3][j / 3][num] > 1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}