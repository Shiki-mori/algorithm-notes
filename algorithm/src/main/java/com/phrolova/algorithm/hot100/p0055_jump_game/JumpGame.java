package com.phrolova.algorithm.hot100.p0055_jump_game;

public class JumpGame {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) {
                return false;
            }
            maxReach = Math.max(maxReach, nums[i] + i);
        }

        return true;
    }

    public static void main(String[] args) {
    }
}
