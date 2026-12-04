package com.phrolova.algorithm.hot100.p0078_subsets;

import java.util.*;

// 回溯
public class Subsets {
    private List<List<Integer>> res = new ArrayList<>();
    private List<Integer> path = new ArrayList<>();
    private int length;

    public List<List<Integer>> subsets(int[] nums) {
        length = nums.length;
        backtrack(nums, 0);
        return res;
    }

    private void backtrack(int[] nums, int start) {
        res.add(new ArrayList<>(path));
        for (int i = start; i < length; i++) {
            path.add(nums[i]);
            backtrack(nums, i + 1);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
    }
}

// ---------------------------------------------------------
// dfs

class SubsetsDFS {
    private List<List<Integer>> res = new ArrayList<>();
    private List<Integer> path = new ArrayList<>();
    private int length;

    public List<List<Integer>> subsets(int[] nums) {
        length = nums.length;
        dfs(nums, 0);
        return res;
    }

    private void dfs(int[] nums, int i) {
        // 到叶子，收集答案
        if (i == length) {
            res.add(new ArrayList<>(path));
            return;
        }
        path.add(nums[i]); // 选 nums[i]
        dfs(nums, i + 1);
        path.remove(path.size() - 1); // 不选 nums[i]
        dfs(nums, i + 1);
    }

    public static void main(String[] args) {
    }
}
