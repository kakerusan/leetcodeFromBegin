package 水资源分配优化;

import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
        //最小生成树 源点+并查集
        UnionFind uf = new UnionFind(n + 1);
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                Comparator.comparingInt(a -> a[2])
        );

        //边放入优先级队列中
        for(int i = 1; i <= n; i++) {
            pq.offer(new int[] {
                    0, i, wells[i - 1]
            });
        }
        for(int[] pipe : pipes) {
            pq.offer(pipe);
        }

        //每次取权值最小的边，尝试连接，并记录连接成功总成本
        int res = 0;
        while(uf.getCount() > 1) {//只剩一个连通分量时停止
            int[] cur = pq.poll();
            int a = cur[0];
            int b = cur[1];
            int cost = cur[2];
            if(uf.union(a, b)) {
                res += cost;
            }
        }

        return res;
    }

    class UnionFind {
        int[] parent;
        int count;

        public UnionFind(int n) {
            parent = new int[n];
            count = n;
            for (int i = 0; i < n; i++) {// 节点1~n，0不用
                parent[i] = i;
            }
        }

        public int find(int i) {
            // while (i != parent[i]) {
            //     i = parent[i];
            // }
            // return parent[i];
            if(i != parent[i]) {
                parent[i] = find(parent[i]);
            }
            return parent[i];
        }

        public boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
                count--;
                return true;
            }
            return false;
        }

        public int getCount() {
            return count;
        }
    }
}
