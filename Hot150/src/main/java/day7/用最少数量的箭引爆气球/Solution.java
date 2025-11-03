package day7.用最少数量的箭引爆气球;

import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().findMinArrowShots(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}}));
        System.out.println(new Solution().findMinArrowShots(new int[][]{{1, 2}, {3, 4}, {5, 6}, {7, 8}}));
    }
    public int findMinArrowShots(int[][] points) {

        // 按照右端点排序
        Arrays.sort(points, Comparator.comparingInt(a -> a[1]));

        int arrows = 1;
        int arrowPosition = points[0][1]; // 第一根箭射在第一个气球的右端点

        for (int i = 1; i < points.length; i++) {
            // 如果当前气球的左端点大于箭的位置，说明无法被当前箭引爆
            if (points[i][0] > arrowPosition) {
                arrows++;
                arrowPosition = points[i][1]; // 新箭射在当前气球的右端点
            }
            // 如果有重叠，不需要增加箭数，当前箭可以引爆这个气球
        }

        return arrows;
    }

}