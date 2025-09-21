package 最长连续序列;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int longestConsecutive(int[] nums) {
    if (nums.length == 0){
        return 0;
    }
        UnionFind unionFind = new UnionFind(nums.length);
        Map<Integer, Integer> numToIndex = new HashMap<>();

        // 建立数值到索引的映射
        for (int i = 0; i < nums.length; i++) {
            // 避免重复元素
            if (!numToIndex.containsKey(nums[i])) {
                numToIndex.put(nums[i], i);
            }
        }

        // 连接连续的元素
        // 核心修正：遍历Map中的不重复数字，而不是遍历原始数组
        for (int num : numToIndex.keySet()) {
            int currentIndex = numToIndex.get(num); // 获取该数字对应的唯一索引

            // 检查它的后继是否存在，如果存在，则合并它们的集合
            if (numToIndex.containsKey(num + 1)) {
                int nextIndex = numToIndex.get(num + 1);
                unionFind.union(currentIndex, nextIndex);
            }
            // 不需要检查 num - 1，因为 union(a,b) 和 union(b,a) 效果一样
            // 当循环到 num-1 时，它自然会去检查 num，从而建立连接。
            // 保留对 num-1 的检查也不会出错，只是略有冗余。
        }

        // 找到最大的连通分量大小
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            int root = unionFind.find(i); // 找到根节点
            max = Math.max(max, unionFind.getRank(root)); // 取根节点的rank（集合大小）
        }

        return max;
    }

    private class UnionFind {
        private final int[] parent;
        private final int[] rank;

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
    }
}