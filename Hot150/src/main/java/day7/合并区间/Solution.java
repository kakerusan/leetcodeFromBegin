package day7.合并区间;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        Solution solution = new Solution();
        int[][] result = solution.merge(intervals);
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + " " + result[i][1]);
        }
        System.out.println();
    }

    public int[][] merge(int[][] intervals) {
        // 边界情况处理
        if (intervals.length == 0) {
            return new int[0][2];
        }
        // 按照起始位置排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        // 使用List存储结果，因为不知道最终有多少个区间
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : intervals) {
            int currentStart = interval[0];
            int currentEnd = interval[1];
            // 如果是第一个区间或者当前区间与上一个区间不重叠
            if (merged.isEmpty() || merged.getLast()[1] < currentStart) {
                merged.add(new int[]{currentStart, currentEnd});
            } else {
                // 合并区间：更新上一个区间的结束位置
                merged.getLast()[1] = Math.max(merged.getLast()[1], currentEnd);
            }
        }
        // 转换为数组返回
        return merged.toArray(new int[merged.size()][]);
    }

    public int[][] merge2(int[][] intervals) {
        int len = intervals.length;
        if (len < 2) {
            return intervals;
        }
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int left = 0;
        int right = 1;
        ArrayList<int[]> res = new ArrayList<>();
        while (right < len) {
            if (intervals[left][1] >= intervals[right][0]) {
                //能合并
                intervals[left][1] = Math.max(intervals[left][1], intervals[right][1]);
                right++;
            } else {
                res.add(intervals[left]);
                left = right;
                right++;
            }
        }
        // 处理最后一个区间
        res.add(intervals[left]);
        return res.toArray(new int[res.size()][]);

    }


    public int[][] merge3(int[][] intervals) {
        int len = intervals.length;
        if (len < 2) {
            return intervals;
        }
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int left = 0;
        int right = 1;
        ArrayList<int[]> res = new ArrayList<>();
        while (right < len) {
            //先处理能合并的情况
            if (intervals[left][1] >= intervals[right][0]) {
                intervals[left][1] = Math.max(intervals[left][1], intervals[right][1]);
                right++;
            }//不能合并
            else {
                res.add(intervals[left]);
                left = right;
                right++;
            }
        }
        res.add(intervals[left]);
        return res.toArray(new int[res.size()][]);

    }

}