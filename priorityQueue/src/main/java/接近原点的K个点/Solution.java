package 接近原点的K个点;

import java.util.PriorityQueue;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // 使用优先队列（最小堆），按照距离排序
        // 存储的是点的索引，比较依据是到原点的距离
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
                (i, j) -> {
                    // 计算第一个点到原点的距离平方
                    int dist1 = points[i][0] * points[i][0] + points[i][1] * points[i][1];
                    // 计算第二个点到原点的距离平方
                    int dist2 = points[j][0] * points[j][0] + points[j][1] * points[j][1];
                    return dist1 - dist2; // 按距离升序排列
                }
        );

        // 将所有点的索引加入最小堆
        for (int i = 0; i < points.length; i++) {
            minHeap.offer(i);
        }

        // 从堆中取出K个最近的点
        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            int index = minHeap.poll(); // 取出距离最小的点的索引
            res[i][0] = points[index][0]; // 设置x坐标
            res[i][1] = points[index][1]; // 设置y坐标
        }

        return res;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        /*int[][] ints = solution.kClosest(new int[][]{{1, 3}, {-2, 2}}, 1);
        for (int[] anInt : ints) {
            System.out.println(anInt[0] + " " + anInt[1]);
        }*/
        int[][] ints1 = solution.kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2);
        for (int[] anInt : ints1) {
            System.out.println(anInt[0] + " " + anInt[1]);

        }

    }
}