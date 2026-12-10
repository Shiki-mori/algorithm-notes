package com.phrolova.algorithm.hot100.p0062_unique_paths;

import java.util.Arrays;

public class UniquePaths {
    /*
    状态转移方程：dp[i][j]=dp[i-1][j]+dp[i][j-1]
    dp[0][j]=1
    dp[i][0]=1
     */
    public int uniquePaths0(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    // -----------------------------------------------------------
    // 一维数组
    /*
    算第i行需要上一行以及本行左边的值
     */
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];     // 旧的dp[j]是上一行，dp[j-1]是本行左边
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
    }
}
