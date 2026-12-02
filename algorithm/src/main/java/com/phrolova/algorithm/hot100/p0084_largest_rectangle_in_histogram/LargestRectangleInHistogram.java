package com.phrolova.algorithm.hot100.p0084_largest_rectangle_in_histogram;

import java.util.ArrayDeque;
import java.util.Deque;

public class LargestRectangleInHistogram {
    // -------------------------------------------
    // 暴力
    public int largestRectangleAreaBrute(int[] heights) {
        int res = 0;
        int len = heights.length;
        for (int i = 0; i < len; i++) {
            int left = i;
            for (; left >= 0; left--) {
                if (heights[left] < heights[i]) {
                    break;
                }
            }
            int right = i;
            for (; right < len; right++) {
                if (heights[right] < heights[i]) {
                    break;
                }
            }
            res = Math.max(res, (right - left - 1) * heights[i]);
        }
        return res;
    }

    // ------------------------------------------------------
    // 单调栈
    /*
    在遍历中，对于柱子i，向左、向右寻找第一个比i低的柱子
    “向一个方向寻找第一个小于x的值”：单调栈
     */
    public int largestRectangleArea(int[] heights) {
        // 单调栈存下标
        Deque<Integer> leftStack = new ArrayDeque<>();
        Deque<Integer> rightStack = new ArrayDeque<>();

        int len = heights.length;
        int[] left = new int[len];
        int[] right = new int[len];

        for (int i = 0; i < len; i++) {
            while (!leftStack.isEmpty() && heights[leftStack.peek()] >= heights[i]) {
                leftStack.pop();
            }
            left[i] = leftStack.isEmpty() ? -1 : leftStack.peek();
            leftStack.push(i);
        }
        for (int i = len - 1; i >= 0; i--) {
            while (!rightStack.isEmpty() && heights[rightStack.peek()] >= heights[i]) {
                rightStack.pop();
            }
            right[i] = rightStack.isEmpty() ? len : rightStack.peek();
            rightStack.push(i);
        }

        int res = 0;
        for (int i = 0; i < len; i++) {
            res = Math.max(res, (right[i] - left[i] - 1) * heights[i]);
        }

        return res;
    }

    public static void main(String[] args) {
    }
}
