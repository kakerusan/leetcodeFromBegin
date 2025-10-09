package FloodFill.可能的二分法;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        // 构建邻接表
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        // 建立无向图
        for (int[] dislike : dislikes) {
            graph.get(dislike[0]).add(dislike[1]);
            graph.get(dislike[1]).add(dislike[0]);
        }

        // 0表示未染色，1和-1表示两种不同的颜色
        int[] colors = new int[n + 1];

        // 对每个未染色的节点进行DFS
        for (int i = 1; i <= n; i++) {
            if (colors[i] == 0 && !dfs(graph, colors, i, 1)) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(List<List<Integer>> graph, int[] colors, int node, int color) {
        colors[node] = color;

        // 遍历所有邻居节点
        for (int neighbor : graph.get(node)) {
            // 如果邻居节点已经染色且颜色相同，则冲突
            if (colors[neighbor] != 0) {
                if (colors[neighbor] == color) {
                    return false;
                }
            } else {
                // 给邻居节点染上相反的颜色
                if (!dfs(graph, colors, neighbor, -color)) {
                    return false;
                }
            }
        }

        return true;
    }
}
/*
class Solution {
    private static int maxN = 2001, maxM = 20000, cnt;
    private static int[] head = new int[maxN], next = new int[maxM],
            to = new int[maxM], visited = new int[maxN];

    public boolean possibleBipartition(int n, int[][] dislikes) {
        clear(n);
        for (int[] edge : dislikes) {
            push(edge[0], edge[1]);
            push(edge[1], edge[0]);
        }
        for (int i = 1; i <= n; i++) {
            if (visited[i] == -1 && !dfs(i, 0)) {
                return false;
            }
        }
        return true;
    }

    private static boolean dfs(int u, int val) {
        visited[u] = val ^ 1;
        for (int edge = head[u], t; edge >= 0; edge = next[edge]) {
            t = to[edge];
            if (visited[t] == visited[u] || visited[t] == -1 && !dfs(t, visited[u])) {
                return false;
            }
        }
        return true;
    }

    private static void push(int f, int t) {
        next[cnt] = head[f];
        to[cnt] = t;
        head[f] = cnt++;
    }

    private static void clear(int n) {
        cnt = 0;
        for (int i = 1; i <= n; i++) {
            head[i] = visited[i] = -1;
        }
    }
}*/
