package 冗余连接II;

class Solution {
    boolean isCycle = false;
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;

        // 首先检查是否有节点入度为2
        int[] indegree = new int[n + 1];
        int conflictNode = -1;

        for (int[] edge : edges) {
            indegree[edge[1]]++;
            if (indegree[edge[1]] == 2) {
                conflictNode = edge[1];
                break;
            }
        }

        // 如果有节点入度为2，特殊处理
        if (conflictNode != -1) {
            // 找到指向conflictNode的两条边
            int firstEdgeIndex = -1, secondEdgeIndex = -1;
            for (int i = 0; i < n; i++) {
                if (edges[i][1] == conflictNode) {
                    if (firstEdgeIndex == -1) {
                        firstEdgeIndex = i;
                    } else {
                        secondEdgeIndex = i;
                        break;
                    }
                }
            }

            // 检查不包括第二条边是否有环
            UnionFind uf = new UnionFind(n + 1);

            for (int i = 0; i < n; i++) {
                if (i == secondEdgeIndex) continue;
                int u = edges[i][0];
                int v = edges[i][1];
                if (uf.find(u) == uf.find(v)) {
                    // 有环
                } else {
                    uf.union(u, v);
                }
            }

            // 如果去掉第二条边还有环，说明应该删除第一条边
            // 否则删除第二条边
            if (hasCycleWithoutEdge(edges, secondEdgeIndex)) {
                return edges[firstEdgeIndex];
            } else {
                return edges[secondEdgeIndex];
            }
        } else {
            // 没有入度为2的节点，说明只有环
            UnionFind uf = new UnionFind(n + 1);
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                if (uf.find(u) == uf.find(v)) {
                    return edge; // 找到环中的最后一条边
                }
                uf.union(u, v);
            }
        }

        return new int[]{-1, -1};
    }

    private boolean hasCycleWithoutEdge(int[][] edges, int ignoreIndex) {
        UnionFind uf = new UnionFind(edges.length + 1);
        for (int i = 0; i < edges.length; i++) {
            if (i == ignoreIndex) continue;
            int u = edges[i][0];
            int v = edges[i][1];
            if (uf.find(u) == uf.find(v)) {
                return true;
            }
            uf.union(u, v);
        }
        return false;
    }

    private class UnionFind {
        public int[] parent;
        public int[] rank;
        public UnionFind(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }
        public int find(int x) {
            if (x != parent[x]) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        public void union(int x, int y) {
            int xid = find(x);
            int yid = find(y);
            if (xid == yid) {
                isCycle = true;
                return;
            }
            if (rank[xid] < rank[yid]) {
                parent[xid] = yid;
                rank[yid] += rank[xid];
            } else {
                parent[yid] = xid;
                rank[xid] += rank[yid];
            }
        }
        public int getRank(int x) {
            return rank[x];
        }
    }
}
