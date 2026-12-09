package com.phrolova.algorithm.hot100.p0207_course_schedule;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class CourseSchedule {
    public boolean canFinish0(int numCourses, int[][] prerequisites) {
        int count = 0;
        // 邻接表存图
        /*
        例如 prerequisites = [[1,0],[2,0],[3,1],[3,2]] 建出来是：

        graph[0] = [1, 2]     学完 0 可以解锁 1、2
        graph[1] = [3]
        graph[2] = [3]
        graph[3] = []
        */
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
        }

        // 入度数组
        /*
        degree[0] = 0
        degree[1] = 1
        degree[2] = 1
        degree[3] = 2
         */
        int[] degree = new int[numCourses];
        for (List<Integer> g : graph) {
            for (int i = 0; i < g.size(); i++) {
                degree[g.get(i)]++;
            }
        }

        // BFS 拓扑排序
        Queue<Integer> queue = new ArrayDeque<>();
        // 所有入度为0的课入队
        for (int i = 0; i < numCourses; i++) {
            if (degree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            for (int size = queue.size(); size > 0; size--) {
                int cur = queue.poll();
                count++;
                List<Integer> next = graph.get(cur);
                for (int s = 0; s < next.size(); s++) {
                    degree[next.get(s)]--;
                    if (degree[next.get(s)] == 0) {
                        queue.offer(next.get(s));
                    }
                }
            }
        }

        return count == numCourses;
    }

    // ------------------------------------------------------
    // 修改写法

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
            indegree[p[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        int count = 0;
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            count++;
            for (int next : graph.get(cur)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return count == numCourses;
    }

    public static void main(String[] args) {
    }
}
