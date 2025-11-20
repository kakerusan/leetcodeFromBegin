package 课程表;

import java.util.ArrayDeque;
import java.util.ArrayList;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            edges.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            edges.get(prerequisite[1]).add(prerequisite[0]);
            inDegree[prerequisite[0]]++;
        }
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                deque.add(i);
            }
        }
        int visted = 0;

        while (!deque.isEmpty()) {
            visted++;
            int cur = deque.poll();
            for (Integer i : edges.get(cur)) {
                inDegree[i]--;
                if (inDegree[i] == 0) {
                    deque.add(i);
                }
            }
        }
        return visted == numCourses;

    }
}

class Solution2 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        int[] preDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            ArrayList<Integer> preCourseList = graph.get(prerequisite[1]);
            preCourseList.add(prerequisite[0]);
            preDegree[prerequisite[0]]++;
        }
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        int visted = 0;
        for (int i = 0; i < numCourses; i++) {
            if (preDegree[i] == 0) {
                deque.add(i);
            }
        }

        while (!deque.isEmpty()){
            visted++;
            Integer poll = deque.poll();
            for (Integer i : graph.get(poll)) {
                if (--preDegree[i]==0) {
                    deque.add(i);
                }
            }

        }
        return visted==numCourses;


    }
}