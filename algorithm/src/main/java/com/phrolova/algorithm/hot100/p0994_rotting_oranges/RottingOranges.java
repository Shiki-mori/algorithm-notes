package com.phrolova.algorithm.hot100.p0994_rotting_oranges;

import java.util.ArrayDeque;
import java.util.Queue;

public class RottingOranges {
    private int m, n;
    private Queue<int[]> queue;

    private int fresh;

    public int orangesRotting0(int[][] grid) {
        int minute = 0;
        fresh = 0;

        m = grid.length;
        n = grid[0].length;

        queue = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                }
                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                more(cur, grid);
            }
            minute++;
        }

        if (fresh > 0) {
            return -1;
        }
        return minute;
    }

    private void more(int[] cur, int[][] grid) {
        int i = cur[0];
        int j = cur[1];
        if (i - 1 >= 0 && grid[i - 1][j] == 1) {
            grid[i - 1][j] = 2;
            queue.offer(new int[]{i - 1, j});
            fresh--;
        }
        if (i + 1 < m && grid[i + 1][j] == 1) {
            grid[i + 1][j] = 2;
            queue.offer(new int[]{i + 1, j});
            fresh--;
        }
        if (j - 1 >= 0 && grid[i][j - 1] == 1) {
            grid[i][j - 1] = 2;
            queue.offer(new int[]{i, j - 1});
            fresh--;
        }
        if (j + 1 < n && grid[i][j + 1] == 1) {
            grid[i][j + 1] = 2;
            queue.offer(new int[]{i, j + 1});
            fresh--;
        }
    }

    // ----------------------------------------------------
    // 修改写法
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int fresh = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int minutes = 0;

        while (!queue.isEmpty() && fresh > 0) {
            for (int k = queue.size(); k > 0; k--) {
                int[] cur = queue.poll();
                for (int[] d : dirs) {
                    int x = cur[0] + d[0];
                    int y = cur[1] + d[1];
                    if (x < 0 || x >= m || y < 0 || y >= n || grid[x][y] != 1) {
                        continue;
                    }
                    grid[x][y] = 2;
                    fresh--;
                    queue.offer(new int[]{x, y});
                }
            }
            minutes++;
        }

        return fresh > 0 ? -1 : minutes;
    }

    public static void main(String[] args) {
    }
}
