package day13.课程表;

import java.util.ArrayDeque;
import java.util.ArrayList;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // 拓扑排序 edges标识有向图 edges。get(i)标识i的出边
        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();
       // indeg: 记录每个课程的入度（有多少门前置课程）
        int [] indeg = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            edges.add(new ArrayList<>());
        }
        //对于每个课程，如果i是j的先修课程，那么i的出边为j
        for (int[] info : prerequisites) {
            edges.get(info[1]).add(info[0]);  // info[1] → info[0]
            indeg[info[0]]++;                 // info[0] 入度加1
        }

        int count = 0;
        ArrayDeque<Integer> integers = new ArrayDeque<>();
        // 将所有入度为0的课程加入队列
        for (int i = 0; i < numCourses; i++) {
            if (indeg[i] == 0) {
                integers.add(i);
            }
        }

        int visited = 0;
        while (!integers.isEmpty()) {
            visited++;
            int cur = integers.poll();           // 取出一门可以学习的课程
            for (int next : edges.get(cur)) {    // 遍历其后续课程
                indeg[next]--;                   // 减少后续课程的入度
                if (indeg[next] == 0) {          // 如果入度变为0，说明可以学习了
                    integers.add(next);
                }
            }
        }

        return visited == numCourses;

    }
}