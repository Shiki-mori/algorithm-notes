package com.phrolova.algorithm.hot100.p0072_edit_distance;

public class EditDistance {
    /*
    dp[i][j]:word1前i个变成前j个的最少操作数
    dp[i][j]= if(word1[i]==word[j]):dp[i-1][j-1] else:Math.min(
        替换：dp[i-1][j-1]+1
        插入：dp[i][j-1]+1
        删除：dp[i-1][j]+1
    )
     */
    public int minDistance0(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.min(Math.min(dp[i - 1][j - 1], dp[i][j - 1]), dp[i - 1][j]) + 1;
                }
            }
        }

        return dp[m][n];
    }

    // -----------------------------------------------------------
    // 一维压缩

    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[] dp = new int[n + 1];

        for (int j = 0; j <= n; j++) dp[j] = j;

        for (int i = 1; i <= m; i++) {
            int prev = dp[0];
            dp[0] = i;
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = prev;
                } else {
                    dp[j] = Math.min(prev, Math.min(temp, dp[j - 1])) + 1;
                    //               左上          上      左
                }
                prev = temp;
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
    }
}
