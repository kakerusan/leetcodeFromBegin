package 冗余连接;

/**
 * 当我们遍历 edges 数组，逐一将边加入到图中时，我们需要在加入某条边 [u, v] 之前判断：节点 u 和节点 v 是否已经通过其他路径连通了？
 * 如果 u 和 v 已经连通，那么再加入边 [u, v] 就会形成一个环。这条边就是我们要找的冗余连接。
 * 如果 u 和 v 尚未连通，那么加入边 [u, v] 是安全的，它只是将两个独立的连通分量合并起来，不会形成环。
 *
 */
class Solution {
    /**
     * 主方法，用于寻找冗余连接
     * @param edges 图的边列表，例如 [[1,2], [1,3], [2,3]]
     * @return 导致图中形成环的最后一条边
     */
    public int[] findRedundantConnection(int[][] edges) {
        // 节点的数量等于边的数量
        int n = edges.length;

        // 创建一个并查集实例。节点编号从1到n，所以数组大小为 n + 1
        DSU dsu = new DSU(n + 1);

        // 遍历每一条边
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // 尝试合并这条边的两个端点。
            // 如果它们已经在同一个集合中，说明这条边是多余的，形成了环。
            // 因为我们是按顺序遍历的，所以最后找到的这条就是答案。
            if (!dsu.union(u, v)) {
                return edge;
            }
        }

        // 根据题目保证，总会有一个答案，所以这里是理论上不可达的。
        // 返回一个空数组或抛出异常作为防御性编程。
        return new int[0];
    }

    /**
     * 并查集（Disjoint Set Union）数据结构实现
     */
    static class DSU {
        private final int[] parent;

        /**
         * 构造函数，初始化并查集
         * @param size 集合中元素的最大数量
         */
        public DSU(int size) {
            parent = new int[size];
            // 最初，每个元素都自成一个集合，其父节点就是它自己。
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        /**
         * 查找操作：找到元素 x 所在集合的根节点
         * 使用了路径压缩优化，使得查找效率接近 O(1)
         * @param x 要查找的元素
         * @return 元素 x 的根节点
         */
        public int find(int x) {
            // 如果 x 的父节点不是它自己，说明它不是根节点
            if (parent[x] != x) {
                // 递归地查找根节点，并把路径上所有节点的父节点直接指向根节点
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        /**
         * 合并操作：合并包含元素 x 和元素 y 的两个集合
         * @param x 元素 x
         * @param y 元素 y
         * @return 如果 x 和 y 原本就在同一个集合中，返回 false；否则合并成功，返回 true。
         */
        public boolean union(int x, int y) {
            // 找到 x 和 y 各自的根节点
            int rootX = find(x);
            int rootY = find(y);

            // 如果根节点相同，说明 x 和 y 已经连通，再连接它们会形成环
            if (rootX == rootY) {
                return false;
            } else {
                // 如果不连通，则合并它们，这里简单地将 x 的根指向 y 的根
                parent[rootX] = rootY;
                return true;
            }
        }
    }
}