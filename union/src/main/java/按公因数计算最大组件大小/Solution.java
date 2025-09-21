package 按公因数计算最大组件大小;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {

    public static void main(String[] args) {
        int[] nums = {2, 3, 6, 7, 4, 12, 21, 39};
        Solution solution = new Solution();
        System.out.println(solution.largestComponentSize(nums));
    }


    public int largestComponentSize(int[] nums) {
        if (nums.length == 0) {
            return 0;
        } else if (nums.length == 1) {
            return 1;
        }

        // 找到数组中的最大值
        int maxNum = 0;
        for (int num : nums) {
            maxNum = Math.max(maxNum, num);
        }

        // 使用并查集，大小为maxNum+1，索引代表数字本身
        UnionFind unionFind = new UnionFind(maxNum + 1);

        // 对每个数字进行质因数分解，并将该数字与其所有质因数连接
        for (int num : nums) {
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    unionFind.union(num, i);
                    unionFind.union(num, num / i);
                }
            }
        }
        // 统计每个连通分量的大小
        Map<Integer, Integer> componentCount = new HashMap<>();
        int maxComponentSize = 0;

        for (int num : nums) {
            int root = unionFind.find(num);
            int count = componentCount.getOrDefault(root, 0) + 1;
            componentCount.put(root, count);
            maxComponentSize = Math.max(maxComponentSize, count);
        }

        return maxComponentSize;
    }





    private class UnionFind {
        public int[] parent;
        public int[] rank;

        public UnionFind(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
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
            } else if (rank[xid] > rank[yid]) {
                parent[yid] = xid;
                rank[xid] += rank[yid];
            } else {
                parent[yid] = xid;
                rank[xid] += rank[yid];
            }
        }

        public int getRank(int x) {
            return rank[x];
        }

        public int getMaxRank() {
            return Arrays.stream(rank).max().getAsInt();
        }
    }
}