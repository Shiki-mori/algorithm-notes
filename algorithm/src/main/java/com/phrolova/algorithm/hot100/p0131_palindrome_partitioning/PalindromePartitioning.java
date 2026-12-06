package com.phrolova.algorithm.hot100.p0131_palindrome_partitioning;

import java.util.*;

public class PalindromePartitioning {

    private final List<List<String>> res = new ArrayList<>();
    private List<String> path = new ArrayList<>();

    public List<List<String>> partition(String s) {
        backtrack(s, 0);
        return res;
    }

    private void backtrack(String s, int start) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < s.length(); i++) {
            if (!isPalindrome(s, start, i)) {
                continue;
            }
            path.add(s.substring(start, i + 1));   // 做选择：切下[start..i]
            backtrack(s, i + 1);   // 下一段从 i+1 开始
            path.remove(path.size() - 1);     // 撤销选择
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
    }
}

// ----------------------------------------------------------
// dp 预处理回文表

class PalindromePartitioningDP {

    private final List<List<String>> res = new ArrayList<>();
    private List<String> path = new ArrayList<>();
    private boolean[][] isPal;

    public List<List<String>> partition(String s) {
        int n = s.length();

        /*
        isPal[i][j]:s[i..j]是否为回文串
        状态转移方程：isPal[i][j] = s[i]==s[j] && (j-i<=1 || isPal[i+1][j-1])
         */
        isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                isPal[i][j] = s.charAt(i) == s.charAt(j) && (j - i <= 1 || isPal[i + 1][j - 1]);
            }
        }
        backtrack(s, 0);
        return res;
    }

    private void backtrack(String s, int start) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < s.length(); i++) {
            if (!isPal[start][i]) {
                continue;
            }
            path.add(s.substring(start, i + 1));   // 做选择：切下[start..i]
            backtrack(s, i + 1);   // 下一段从 i+1 开始
            path.remove(path.size() - 1);     // 撤销选择
        }
    }

    public static void main(String[] args) {
    }
}
