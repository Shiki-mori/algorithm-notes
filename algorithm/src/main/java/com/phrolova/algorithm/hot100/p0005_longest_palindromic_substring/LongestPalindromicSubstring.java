package com.phrolova.algorithm.hot100.p0005_longest_palindromic_substring;

public class LongestPalindromicSubstring {
    /*
    状态定义：
    boolean dp[i][j]:子串s[i..j]是否为回文
    状态转移：
    dp[i][j]=dp[i+1][j-1] && s[i]==s[j]
    边界：
    长度为1: i==j，一定为回文。
    长度为2: j==i+1，需要s[i]==s[j]
    长度为3: j==i+2，需要s[i]==s[j]

    两种遍历方式：
    1. 按区间长度从短到长。短区间一定先算。
    2. i从大到小，j从i到大。第i+1行一定比第i行先算，第j-1列一定比第j列先算。
     */
    public String longestPalindrome0(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int start = 0;
        int maxLen = 1;

        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = false;
                } else if (len <= 3) {
                    dp[i][j] = true;
                } else {
                    dp[i][j] = dp[i + 1][j - 1] && s.charAt(i) == s.charAt(j);
                }
                // 当前找到的最长回文子串
                if (dp[i][j] && len > maxLen) {
                    start = i;
                    maxLen = len;
                }
            }
        }

        return s.substring(start, start + maxLen);
    }

    // -----------------------------------------------------
    // 按i从大到小，j从i到大的顺序遍历
    public String longestPalindrome1(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int start = 0;
        int maxLen = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                dp[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 3 || dp[i + 1][j - 1]);

                if (dp[i][j] && j - i + 1 > maxLen) {
                    start = i;
                    maxLen = j - i + 1;
                }
            }
        }
        return s.substring(start, start + maxLen);
    }

    // -----------------------------------------------------
    // 中心扩展法
    public String longestPalindrome(String s) {
        int start = 0;
        int maxLen = 1;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expands(s, i, i);
            int len2 = expands(s, i, i + 1);
            int len = Math.max(len1, len2);

            if (len > maxLen) {
                start = i - (len - 1) / 2;
                maxLen = len;
            }
        }
        return s.substring(start, start + maxLen);
    }

    private int expands(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;
    }

    public static void main(String[] args) {
    }
}
