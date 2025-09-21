package 联通网络的操作次数;

class Solution {
    public int makeConnected(int n, int[][] connections) {
        int len = connections.length;
        if (len < n - 1) {
            return -1;
        }
        if (n == 1) {
            return 0;
        }
        UnionFind unionFind = new UnionFind(n);
        int connectedComponents = n;
        for (int[] connection : connections) {
            int x = connection[0];
            int y = connection[1];
            if (unionFind.find(x) != unionFind.find(y)) {
                unionFind.union(x, y);
                connectedComponents--;
            }
        }
        return connectedComponents - 1;
    }

    class UnionFind {
        // parent[i]：i 的父节点（根节点的 parent 是自己）
        private final int[] parent;
        // rank[i]：i 所在树的高度（用于按秩合并，优化树的高度）
        private final int[] rank;

        // 构造函数：初始化 n 个节点（0-based 或 1-based 均可，需和输入匹配）
        public UnionFind(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i; // 初始时每个节点的父节点是自己
                rank[i] = 1;   // 初始时每个树的高度是 1
            }
        }

        // 查找根节点（带路径压缩：让后续查找更快）
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // 路径压缩：直接指向根节点
            }
            return parent[x];
        }

        // 合并两个节点所在的集合（按秩合并：让树更矮）
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) return; // 已在同一集合，无需合并

            // 矮树合并到高树的根下，保持树矮
            if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++; // 两棵树一样高，合并后根的高度+1
            }
        }
    }
}