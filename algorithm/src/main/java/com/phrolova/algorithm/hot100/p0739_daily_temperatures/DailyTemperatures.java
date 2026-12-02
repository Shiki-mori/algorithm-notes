package com.phrolova.algorithm.hot100.p0739_daily_temperatures;

import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();

        int len = temperatures.length;

        int[] res = new int[len];
        for (int i = 0; i < len; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int diff = stack.pop();
                res[diff] = i - diff;
            }
            stack.push(i);
        }

        return res;
    }

    public static void main(String[] args) {
    }
}
