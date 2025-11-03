package day13.除法求值;

import java.util.*;

class Solution {
    public double[] calcEquation(
            List<List<String>> equations,
            double[] values,
            List<List<String>> queries) {
        int equationSize = equations.size();
        UnionFind unionFind = new UnionFind(2 * equationSize);
        HashMap<String, Integer> hashMap = new HashMap<>();
        int id = 0;
        for (int i = 0; i < equationSize; i++) {
            List<String> equation = equations.get(i);
            String a = equation.get(0);
            String b = equation.get(1);
            if (!hashMap.containsKey(a)) {
                hashMap.put(a, id);
                id++;
            }
            if (!hashMap.containsKey(b)) {
                hashMap.put(b, id);
                id++;
            }
            unionFind.union(hashMap.get(a), hashMap.get(b), values[i]);
        }
        int querySize = queries.size();
        double[] res = new double[querySize];
        for (int i = 0; i < querySize; i++) {
            String var1 = queries.get(i).get(0);
            String var2 = queries.get(i).get(1);
            if (!hashMap.containsKey(var1) || !hashMap.containsKey(var2)) {
                res[i] = -1d;
            } else {
                res[i] =
                        unionFind.isConnected(hashMap.get(var1), hashMap.get(var2))
                                ? unionFind.getRank(hashMap.get(var1)) / unionFind.getRank(hashMap.get(var2)) : -1d;
            }
        }
        return res;


    }

    // 并查集
    private class UnionFind {

        //父节点0
        private final int[] parent;
        //当前节点的权重
        private final double[] rank;


        public UnionFind(int i) {
            parent = new int[i];
            rank = new double[i];
            for (int j = 0; j < i; j++) {
                parent[j] = j;
                rank[j] = 1d;
            }
        }

        public double getRank(int i) {
            return rank[i];
        }

        public int find(int i) {
            if (i != parent[i]) {
                int oldParent = parent[i];
                parent[i] = find(parent[i]);
                rank[i] *= rank[oldParent];
            }
            return parent[i];
        }

        public void union(int i, int j, double value) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
                rank[rootI] = rank[j] * value / rank[i];
            }
        }

        public boolean isConnected(int i, int j) {
            return find(i) == find(j);
        }
    }
}
//bfs
class Solution2 {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        int nvars = 0;
        Map<String, Integer> variables = new HashMap<String, Integer>();

        // 统计变量个数并建立映射
        int n = equations.size();
        for (List<String> equation : equations) {
            if (!variables.containsKey(equation.get(0))) {
                variables.put(equation.getFirst(), nvars++);
            }
            if (!variables.containsKey(equation.get(1))) {
                variables.put(equation.get(1), nvars++);
            }
        }

        // 构建邻接表和权重矩阵
        List<Integer>[] edges = new ArrayList[nvars];
        double[][] weights = new double[nvars][nvars];

        for (int i = 0; i < nvars; i++) {
            edges[i] = new ArrayList<Integer>();
        }

        for (int i = 0; i < n; i++) {
            int va = variables.get(equations.get(i).get(0));
            int vb = variables.get(equations.get(i).get(1));
            edges[va].add(vb);
            edges[vb].add(va);
            weights[va][vb] = values[i];
            weights[vb][va] = 1.0 / values[i];
        }

        // 处理查询
        int queriesCount = queries.size();
        double[] ret = new double[queriesCount];

        for (int i = 0; i < queriesCount; i++) {
            List<String> query = queries.get(i);
            double result = -1.0;

            if (variables.containsKey(query.get(0)) && variables.containsKey(query.get(1))) {
                int ia = variables.get(query.get(0));
                int ib = variables.get(query.get(1));

                if (ia == ib) {
                    result = 1.0;
                } else {
                    Queue<Integer> points = new LinkedList<Integer>();
                    points.offer(ia);
                    double[] ratios = new double[nvars];
                    Arrays.fill(ratios, -1.0);
                    ratios[ia] = 1.0;

                    while (!points.isEmpty() && ratios[ib] < 0) {
                        int cur = points.poll();
                        for (int next : edges[cur]) {
                            if (ratios[next] < 0) {
                                ratios[next] = ratios[cur] * weights[cur][next];
                                points.offer(next);
                            }
                        }
                    }
                    result = ratios[ib];
                }
            }
            ret[i] = result;
        }
        return ret;
    }
}
