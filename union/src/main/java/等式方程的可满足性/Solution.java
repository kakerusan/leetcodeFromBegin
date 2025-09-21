package 等式方程的可满足性;

/**
 * 为此设计算法如下：
 *
 * 遍历 所有等式，将等式两边的顶点进行合并；
 * 再遍历所有 不等式，检查每一个不等式的两个变量是不是同在一个连通分量里。如果是，返回 false 表示有矛盾 。如果所有检查都没有矛盾，返回 true
 *
 */
class Solution {
    public boolean equationsPossible(String[] equations) {
        UnionFind unionFind = new UnionFind(26);
        for (String equation : equations) {
            if (equation.charAt(1) == '='){
                unionFind.union(equation.charAt(0) - 'a', equation.charAt(3) - 'a');
            }
        }
        for (String equation : equations) {
            if (equation.charAt(1) == '!') {
                if (unionFind.find(equation.charAt(0) - 'a') == unionFind.find(equation.charAt(3) - 'a')) {
                    return false;
                }
            }
        }
        return true;
        
    }
    private class UnionFind {
        private final int[] parent;
        private final int[] rank;
        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 1;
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
                return;
            }
            if (rank[xid] < rank[yid]) {
                parent[xid] = yid;
                rank[yid] += rank[xid];
            }else if (rank[xid] > rank[yid]){
                parent[yid] = xid;
                rank[xid] += rank[yid];
            }else  {
                parent[yid] = xid;
                rank[xid] += rank[yid];
            }
        }
    }
}