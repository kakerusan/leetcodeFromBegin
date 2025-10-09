package FloodFill.判断二分图;

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colors = new int[n];
        for (int i = 0; i < n; i++) {
            if (colors[i] != 0) continue;
            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            colors[i] = 1;
            while (!queue.isEmpty()) {
                int x = queue.poll();
                for (int y : graph[x]) {
                    if (colors[y] == 0) {
                        colors[y] = -colors[x];
                        queue.offer(y);
                    } else if (colors[y] == colors[x]) {
                        return false;
                    }
                }
            }
        }
        return true;

    }
}