package com.phrolova.algorithm.hot100.p0322_coin_change;

import java.util.Arrays;

public class CoinChange {

    /*
    dp[i]=凑到i需要的最少硬币个数
    dp[i]=min(dp[i-a]+1),a 取遍 coins 中所有 <= i 的面额

    dp[0]=0
     */

    // 初版写法
    public int coinChange0(int[] coins, int amount) {
        Arrays.sort(coins);

        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < coins.length && coins[j] <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
            }
        }

        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }

    // ----------------------------------------------
    // 修改写法
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i - coin] + 1, dp[i]);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
    }
}
