package 连接所有点的最小费用;

import java.util.Comparator;
import java.util.PriorityQueue;

class                                                                                               Solution {
    public int minCostConnectPoints(int[][] points) {
        //MST问题 Kruskal求解
        int n = points.length;
        int rows = points.length;
        int cols = points.length;
        UnionFind uf = new UnionFind(n);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                Comparator.comparingInt(a -> a[2])
        );//优先级队列，保存边集，按权值从小到达排序

        //保存所有边权值
        for(int i = 0; i < rows; i++) {
            int[] a = points[i];
            for(int j = i + 1; j < cols; j++) {
                int[] b = points[j];
                int value = Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
                pq.offer(new int[]{i, j, value});
            }
        }

        int res = 0;
        while (uf.getCount() > 1) {
            int[] edge = pq.poll();//每次取出最小权值的边，加入到点集中
            int a = edge[0];
            int b = edge[1];
            int value = edge[2];
            if(uf.union(a, b)) {//能加入，计算总权值，不能加入，选择下一条边
                res += value;
            }
        }

        return res;
    }

    class UnionFind {
        int[] parent;
        int[] rank;
        int count;

        public UnionFind (int n) {
            parent = new int[n];
            rank = new int[n];
            count = n;
            for(int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        public int find (int i) {
            if(i != parent[i]) {
                parent[i] = find(parent[i]);
            }
            return parent[i];
        }

        public boolean union (int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if(rootI != rootJ) {
                if(rank[rootI] < rank[rootJ]) {
                    parent[rootI] = rootJ;
                } else if(rank[rootI] > rank[rootJ]) {
                    parent[rootJ] = rootI;
                } else {
                    parent[rootI] = rootJ;
                    rank[rootJ]++;
                }
                count--;
                return true;
            }
            return false;
        }

        public int getCount () {
            return count;
        }
    }
}
