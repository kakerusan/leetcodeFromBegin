package FloodFill.滑动谜题;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.slidingPuzzle(new int[][]{{1, 2, 3}, {4, 0, 5}})); // 应该输出1
        System.out.println(solution.slidingPuzzle(new int[][]{{1, 2, 3}, {4, 5, 0}})); // 应该输出2
    }

    public int slidingPuzzle(int[][] board) {
        // 目标状态
        String target = "123450";

        // 将初始二维数组转换为字符串
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                sb.append(board[i][j]);
            }
        }
        String start = sb.toString();

        if (start.equals(target)) {
            return 0;
        }

        // 邻接关系：每个位置可以与哪些位置交换
        int[][] neighbors = new int[][]{
                {1, 3},           // 位置0可以与位置1,3交换
                {0, 2, 4},        // 位置1可以与位置0,2,4交换
                {1, 5},           // 位置2可以与位置1,5交换
                {0, 4},           // 位置3可以与位置0,4交换
                {1, 3, 5},        // 位置4可以与位置1,3,5交换
                {2, 4}            // 位置5可以与位置2,4交换
        };

        // BFS
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.offer(start);
        visited.add(start);

        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String current = queue.poll();
                if (current.equals(target)) {
                    return steps;
                }
                // 找到0的位置
                int zeroIndex = current.indexOf('0');
                // 尝试与所有相邻位置交换
                for (int neighbor : neighbors[zeroIndex]) {
                    String next = swap(current, zeroIndex, neighbor);
                    if (!visited.contains(next)) {
                        queue.offer(next);
                        visited.add(next);
                    }
                }
            }
            steps++;
        }

        return -1; // 无法达到目标状态
    }

    // 交换字符串中两个位置的字符
    private String swap(String str, int i, int j) {
        char[] chars = str.toCharArray();
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
        return new String(chars);
    }
}
