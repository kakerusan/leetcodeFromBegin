package 由斜杠划分区域;

class Solution {
    public int regionsBySlashes(String[] grid) {
        int n = grid.length;
        // 将每个1x1的格子划分为2x2的4个小三角形或看作4个区域
        // 但实际上我们使用更简单的方法：将每个格子划分为4个三角形区域
        // 或者将每个1x1格子放大为3x3的网格处理

        // 这里使用将每个格子分成4个三角形的方法
        UnionFind uf = new UnionFind(4 * n * n);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int root = 4 * (i * n + j); // 当前格子的起始索引
                char ch = grid[i].charAt(j);

                // 根据字符类型连接格子内的区域
                if (ch == ' ') {
                    // 空格，连接所有4个三角形
                    uf.union(root, root + 1);
                    uf.union(root + 1, root + 2);
                    uf.union(root + 2, root + 3);
                } else if (ch == '/') {
                    // '/' 连接0和3，连接1和2
                    uf.union(root, root + 3);
                    uf.union(root + 1, root + 2);
                } else if (ch == '\\') {
                    // '\\' 连接0和1，连接2和3
                    uf.union(root, root + 1);
                    uf.union(root + 2, root + 3);
                }

                // 连接相邻格子
                // 向右连接
                if (j + 1 < n) {
                    uf.union(root + 1, 4 * (i * n + j + 1) + 3);
                }
                // 向下连接
                if (i + 1 < n) {
                    uf.union(root + 2, 4 * ((i + 1) * n + j));
                }
            }
        }

        return uf.getCount();
    }

    // 并查集类
    static class UnionFind {
        private final int[] parent;
        private int count;

        public UnionFind(int n) {
            parent = new int[n];
            count = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // 路径压缩
            }
            return parent[x];
        }

        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                parent[rootX] = rootY;
                count--;
            }
        }

        public int getCount() {
            return count;
        }
    }
}
