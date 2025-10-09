package 二叉树的最近公共祖先.收集树上所有苹果的最少时间;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    List<List<Integer>> adj; // 邻接表
    boolean[] hasApple;      // 苹果标记

    public int minTime(int n, int[][] edges, List<Boolean> hasAppleList) {
        // 1. 初始化邻接表和 hasApple 数组
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        this.hasApple = new boolean[n];
        for (int i = 0; i < n; i++) {
            this.hasApple[i] = hasAppleList.get(i);
        }

        // 2. 构建邻接表
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u); // 无向图
        }

        // 3. 从节点 0 开始 DFS，父节点为 -1 (表示没有父节点)
        // DFS 函数会返回从当前节点开始收集苹果并返回当前节点所需的时间
        // 但对于根节点 0，我们不需要它“返回”的时间，因为它就是终点。
        // 所以我们直接调用 dfs(0, -1) 来计算总时间。
        return dfs(0, -1);
    }

    /**
     * DFS 函数，计算从 currentNode 出发，收集其子树中所有苹果，并返回 currentNode 所需的时间。
     *
     * @param currentNode 当前访问的节点
     * @param parent      当前节点的父节点，用于避免回溯
     * @return 收集完子树苹果并返回 currentNode 所需的时间。
     *         如果子树中没有苹果，且 currentNode 自己也没有苹果，则返回 0。
     *         否则，返回 (收集子树苹果时间 + 2)
     */
    private int dfs(int currentNode, int parent) {
        int timeToCollectSubtree = 0; // 收集所有子树苹果所需的时间

        // 遍历当前节点的所有邻居
        for (int child : adj.get(currentNode)) {
            // 避免回溯到父节点
            if (child == parent) {
                continue;
            }

            // 递归调用 DFS，获取从子节点出发收集苹果并返回子节点的时间
            int timeFromChild = dfs(child, currentNode);

            // 如果 timeFromChild > 0 (说明子树中有苹果)，
            // 或者子节点自身有苹果 (hasApple[child] == true)，
            // 那么我们就必须从 currentNode 走到 child，再从 child 走回来。
            // 这会花费 2 秒。
            if (timeFromChild > 0 || hasApple[child]) {
                timeToCollectSubtree += timeFromChild + 2;
            }
        }

        return timeToCollectSubtree;
    }
}