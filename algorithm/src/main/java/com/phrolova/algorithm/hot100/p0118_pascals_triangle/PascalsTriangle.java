package com.phrolova.algorithm.hot100.p0118_pascals_triangle;

import com.phrolova.algorithm.hot100.common.ListNode;

import java.util.*;

public class PascalsTriangle {
    // ------------------------------------
    // 初版写法
    public List<List<Integer>> generate0(int numRows) {
        List<List<Integer>> res = new ArrayList<>();

        int dp[][] = new int[numRows][numRows];
        dp[0][0] = 1;

        for (int i = 0; i < numRows; i++) {
            List<Integer> curList = new ArrayList<Integer>();
            curList.add(1);
            if (i > 0) {
                dp[i - 1][i - 1] = 1;
            }

            if (i > 0) {
                for (int j = 1; j < i - 1; j++) {
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                    curList.add(dp[i][j]);
                }
                curList.add(1);
            }
            res.add(curList);
        }

        return res;
    }

    // --------------------------------------------
    // 修正写法

    public List<List<Integer>> generate1(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        int[][] dp = new int[numRows][numRows];

        for (int i = 0; i < numRows; i++) {
            List<Integer> cur = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                }
                cur.add(dp[i][j]);
            }
            res.add(cur);
        }
        return res;
    }

    // -------------------------------------
    // O(1)空间

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> cur = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || i == j) {
                    cur.add(1);
                } else {
                    List<Integer> prev = res.get(i - 1);
                    cur.add(prev.get(j) + prev.get(j - 1));
                }
            }
            res.add(cur);
        }
        return res;
    }

    public static void main(String[] args) {
    }
}
