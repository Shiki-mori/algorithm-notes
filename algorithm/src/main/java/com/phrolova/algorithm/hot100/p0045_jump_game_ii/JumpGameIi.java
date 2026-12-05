package com.phrolova.algorithm.hot100.p0045_jump_game_ii;

public class JumpGameIi {
    public int jump(int[] nums) {
        int jumps = 0;     // 当前已跳跃次数
        int curEnd = 0;   // 当前层的右边界
        int farthest = 0; // 在当前层扫描时，下一跳最远能到哪

        int len = nums.length;

        for (int i = 0; i < len - 1; i++) {
            farthest = Math.max(farthest, nums[i] + i);
            if (i == curEnd) {
                jumps++;
                curEnd = farthest;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
    }
}
