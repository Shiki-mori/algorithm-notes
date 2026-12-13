package com.phrolova.algorithm.hot100.p1143_longest_common_subsequence;

public class LongestCommonSubsequence {
    /*
    状态定义：
    dp[i][j]:text1的前i个字符与text2的前j个字符的LCS长度
    状态转移：
    dp[i][j]= if (text1[i]==text2[j]) : dp[i-1][j-1]+1 else : max(dp[i-1][j],dp[i][j-1])
     */
    public int longestCommonSubsequence0(String text1, String text2) {
        int l1 = text1.length();
        int l2 = text2.length();
        int[][] dp = new int[l1 + 1][l2 + 1];

        for (int i = 1; i < l1 + 1; i++) {
            for (int j = 1; j < l2 + 1; j++) {
                if (text1.charAt(i - 1) == (text2.charAt(j - 1))) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[l1][l2];
    }

    // ------------------------------------------------------
    // 一维压缩

    public int longestCommonSubsequence(String text1, String text2) {
        int l1 = text1.length();
        int l2 = text2.length();

        int[] dp = new int[l2 + 1];

        for (int i = 1; i < l1 + 1; i++) {
            int prev = 0;
            for (int j = 1; j < l2 + 1; j++) {
                int temp = dp[j];
                if (text1.charAt(i - 1) == (text2.charAt(j - 1))) {
                    dp[j] = prev + 1;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prev = temp;
            }
        }

        return dp[l2];
    }

    public static void main(String[] args) {
    }
}
