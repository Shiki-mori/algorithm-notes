package com.phrolova.algorithm.hot100.p0079_word_search;

public class WordSearch {

    private int m, n;

    public boolean exist(char[][] board, String word) {
        m = board.length;
        n = board[0].length;

        // ----------剪枝1: 字符计数------------
        int[] cnt = new int[128];
        for (char[] row : board) {
            for (char c : row) {
                cnt[c]++;
            }
        }
        for (char c : word.toCharArray()) {
            if (--cnt[c] < 0)
                return false;
        }

        // ----------剪枝2: 反转单词------------
        char first = word.charAt(0);
        char last = word.charAt(word.length() - 1);
        int firstCnt = 0, lastCnt = 0;
        for (char[] row : board) {
            for (char c : row) {
                if (c == first) {
                    firstCnt++;
                }
                if (c == last) {
                    lastCnt++;
                }
            }
        }
        if (firstCnt > lastCnt) {
            word = new StringBuilder(word).reverse().toString();
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(board, word, i, j, 0))
                    return true;
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int j, int k) {
        if (i < 0 || j < 0 || i >= m || j >= n || board[i][j] != word.charAt(k)) {
            return false;
        }
        if (k == word.length() - 1) {
            return true;
        }
        char tmp = board[i][j];
        board[i][j] = '#';    // 选择并标记
        boolean found = dfs(board, word, i + 1, j, k + 1)
                || dfs(board, word, i, j + 1, k + 1)
                || dfs(board, word, i - 1, j, k + 1)
                || dfs(board, word, i, j - 1, k + 1);
        board[i][j] = tmp;    // 撤销选择，取消标记
        return found;
    }

    public static void main(String[] args) {
    }
}
