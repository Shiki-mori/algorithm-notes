package com.phrolova.algorithm.hot100.p0022_generate_parentheses;

import java.util.*;

public class GenerateParentheses {
    private final List<String> res = new ArrayList<>();
    private final StringBuilder path = new StringBuilder();

    public List<String> generateParenthesis(int n) {
        backtrack(n, 0, 0);
        return res;
    }

    private void backtrack(int n, int open, int close) {
        if (path.length() == 2 * n) {
            res.add(path.toString());
            return;
        }
        if (open < n) {
            path.append('(');
            backtrack(n, open + 1, close);
            path.deleteCharAt(path.length() - 1);
        }
        if (close < open) {
            path.append(')');
            backtrack(n, open, close + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }

    public static void main(String[] args) {
    }
}
