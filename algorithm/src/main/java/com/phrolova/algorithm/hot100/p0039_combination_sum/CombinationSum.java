package com.phrolova.algorithm.hot100.p0039_combination_sum;

import java.util.*;

public class CombinationSum {
    private final List<List<Integer>> res = new ArrayList<>();
    private final List<Integer> path = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        backtrack(candidates, target, 0);
        return res;
    }

    private void backtrack(int[] candidates, int remain, int index) {
        if (remain == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            if (candidates[i] > remain) {
                break;
            }
            path.add(candidates[i]);
            backtrack(candidates, remain - candidates[i], i);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
    }
}

// -----------------------------------------------------------
// dfs

class CombinationSumDFS {
    private final List<List<Integer>> res = new ArrayList<>();
    private final List<Integer> path = new ArrayList<>();

    public List<List<Integer>> combinationSumDFS(int[] candidates, int target) {
        Arrays.sort(candidates);
        dfs(candidates, target, 0);
        return res;
    }

    private void dfs(int[] candidates, int remain, int i) {
        if (remain == 0) {
            res.add(new ArrayList<>(path));
            return;
        }
        if (i == candidates.length || candidates[i] > remain) {
            return;
        }

        path.add(candidates[i]);
        dfs(candidates, remain - candidates[i], i);     // 选
        path.remove(path.size() - 1);
        dfs(candidates, remain, i + 1);     // 不选，跳过candidates[i]
    }

    public static void main(String[] args) {
    }
}
