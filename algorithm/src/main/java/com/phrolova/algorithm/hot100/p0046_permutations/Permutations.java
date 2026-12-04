package com.phrolova.algorithm.hot100.p0046_permutations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// -------------------------------------------------------
// 回溯（used 数组标记）
/*
把"逐位填数"画成决策树：第 k 层决定排列的第 k 位，分支 = 还没用过的数，叶子 = 一个完整排列
回溯三要素：
  路径：path，已经填好的数
  选择列表：used[i] == false 的数
  结束条件：path.size() == nums.length
做选择 -> 递归 -> 撤销选择，做与撤销必须严格对称
坑：收集答案时要 new ArrayList<>(path) 拷贝，否则存的都是同一个引用，最后全是空列表
 */

public class Permutations {

    private final List<List<Integer>> res = new ArrayList<>();
    private final List<Integer> path = new ArrayList<>();
    private boolean[] used;

    public List<List<Integer>> permute(int[] nums) {
        used = new boolean[nums.length];
        backtrack(nums);
        return res;
    }

    private void backtrack(int[] nums) {
        if (path.size() == nums.length) {     // 到达叶子，收集一个排列
            res.add(new ArrayList<>(path));   // 拷贝！
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {      // 已经在路径里，跳过
                continue;
            }
            path.add(nums[i]);      // 做选择
            used[i] = true;
            backtrack(nums);
            path.remove(path.size() - 1);       // 撤销选择
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(new Permutations().permute(new int[]{1, 2, 3}));
        System.out.println(new PermutationsSwap().permute(new int[]{1, 2, 3}));
    }
}

// ---------------------------------------------------------
// 回溯（原地交换）
/*
nums[0..first) 是已经确定的前缀，nums[first..n) 是还没用的数
第 first 位依次和 [first, n) 中的每个数交换，递归处理 first + 1，回来后再换回去
省掉了 used 数组，但输出不是字典序；含重复元素的 47 题用 used 写法更好剪枝
 */
class PermutationsSwap {

    private final List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums, 0);
        return res;
    }

    private void backtrack(int[] nums, int first) {
        if (first == nums.length) {
            List<Integer> perm = new ArrayList<>(nums.length);
            for (int num : nums) {
                perm.add(num);
            }
            res.add(perm);
            return;
        }
        for (int i = first; i < nums.length; i++) {
            swap(nums, first, i);       // 做选择：把 nums[i] 放到第 first 位
            backtrack(nums, first + 1);
            swap(nums, first, i);       // 撤销选择
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
