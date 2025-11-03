package day13.课程表II;

import java.util.ArrayDeque;
import java.util.ArrayList;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();
        int [] indeg = new int[numCourses];
        int [] res = new int[numCourses];
        int count = 0;
        for (int i = 0; i < numCourses; i++) {
            edges.add(new ArrayList<>());
        }
        //连接边
        for (int[] info : prerequisites) {
            edges.get(info[1]).add(info[0]);
            indeg[info[0]]++;
        }
        ArrayDeque<Integer> integers = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indeg[i] == 0) {
                integers.add(i);
            }
        }
        while (!integers.isEmpty()) {
            int cur = integers.poll();
            res[count++] = cur;
            for (int next : edges.get(cur)) {
                indeg[next]--;
                if (indeg[next] == 0) {
                    integers.add(next);
                }
            }
        }
        return count == numCourses ? res : new int[0];
    }
}