package com.phrolova.algorithm.hot100.p0279_perfect_squares;

public class PerfectSquares {
    public int numSquares(int n) {
        /*
        dp[i] = 和为 i 的完全平方数的最少数量
        i: dp[i]
        i - j * j : dp[i - j * j] = dp[i] - 1
        dp[i]=min(dp[i-j*j]+1)

        dp[0]=0
        */
        int[] dp = new int[n + 1];
        /*
        错误写法：贪心，只取最大的平方数
        for (int i = 1; i <= n; i++) {
            int j = 1;
            while (j * j <= i) {
                j++;
            }
            j--;
            dp[i] = dp[i - j * j] + 1;
        }
        */
        for (int i = 1; i <= n; i++) {
            dp[i] = i;
            for (int j = 1; j * j <= i; j++) {
                // 每轮都与上一轮的自己比较
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
    }
}
