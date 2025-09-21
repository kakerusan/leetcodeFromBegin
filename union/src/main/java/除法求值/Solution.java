package 除法求值;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        int equationSize = equations.size();
        UnionFind unionFind = new UnionFind(2 * equationSize);
        HashMap<String, Integer> hashMap = new HashMap<>();
        int id = 0;
        for (int i = 0; i < equationSize; i++) {
            List<String> equation = equations.get(i);
            String var1 = equation.get(0);
            String var2 = equation.get(1);
            if (!hashMap.containsKey(var1)) {
                hashMap.put(var1, id);
                id++;
            }
            if (!hashMap.containsKey(var2)) {
                hashMap.put(var2, id);
                id++;
            }
            unionFind.union(hashMap.get(var1), hashMap.get(var2), values[i]);
        }
        int querySize = queries.size();
        double[] res = new double[querySize];
        for (int i = 0; i < querySize; i++) {
            String var1 = queries.get(i).get(0);
            String var2 = queries.get(i).get(1);
            if (hashMap.containsKey(var1) && hashMap.containsKey(var2)) {
                res[i] = unionFind.isConnected(hashMap.get(var1), hashMap.get(var2));
            } else
                res[i] = -1.0d;

        }
        return res;
    }

    private class UnionFind {
        private final int[] parent;
        //把父节点作为分母时的商
        private final double[] weight;

        public UnionFind(int n) {
            parent = new int[n];
            weight = new double[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
            Arrays.fill(weight, 1.0d);
        }

        public void union(int x, int y, double value) {
            int rootX = find(x);
            int rootY = find(y);
            parent[rootX] = rootY;
            weight[rootX] = weight[y] * value / weight[x];
        }

        public int find(int x) {
            if (x != parent[x]) {
                int origin = parent[x];
                parent[x] = find(parent[x]);
                weight[x] *= weight[origin];
            }
            return parent[x];
        }

        public double isConnected(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            // 注意：由于 find 执行了「完全压缩」的路径压缩优化，两个 find 执行完成以后
            // 如果 x 和 y 在同一个集合中，此时它们的父亲结点已经指向同一个根结点了
            if (rootX == rootY) {
                // 在一个集合中，返回权值商
                return weight[x] / weight[y];
            } else {
                // 不在一个集合中，返回 -1
                return -1.0d;
            }
        }
    }
}