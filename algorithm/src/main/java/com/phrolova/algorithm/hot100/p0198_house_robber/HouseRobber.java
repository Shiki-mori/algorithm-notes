package com.phrolova.algorithm.hot100.p0198_house_robber;

public class HouseRobber {
    // 初版写法
    public int rob0(int[] nums) {
        /*
        偷到第i间房时的最大金额：
        dp[i]=max(dp[i-2]+nums[i], dp[i-3]+nums[i])
        */
        int length = nums.length;
        int[] dp = new int[length];

        dp[0] = nums[0];
        if (length == 1) {
            return dp[0];
        }

        dp[1] = Math.max(nums[0], nums[1]);
        if (length == 2) {
            return dp[1];
        }

        dp[2] = nums[0] + nums[2];

        for (int i = 3; i < length; i++) {
            dp[i] = Math.max(dp[i - 2] + nums[i], dp[i - 3] + nums[i]);
        }

        return Math.max(dp[length - 2], dp[length - 1]);
    }

    // --------------------------------------------------
    // O(1)额外空间

    public int rob1(int[] nums) {

        int length = nums.length;

        int dp0 = nums[0];
        if (length == 1) {
            return dp0;
        }

        int dp1 = nums[1];
        if (length == 2) {
            return Math.max(dp0, dp1);
        }

        int dp2 = nums[0] + nums[2];
        int dp = dp2;

        for (int i = 3; i < length; i++) {
            dp = Math.max(dp1 + nums[i], dp0 + nums[i]);
            dp0 = dp1;
            dp1 = dp2;
            dp2 = dp;
        }

        return Math.max(dp, dp1);
    }

    // -----------------------------------------
    // 更好的状态定义方式
    public int rob(int[] nums) {
        /*
        定义dp[i]:截至前i间房，最多能偷多少
        dp[i]=max(dp[i-1], dp[i-2]+nums[i])
         */
        int prev2 = 0;
        int prev1 = 0;

        for (int num : nums) {
            int cur = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
    }
}
