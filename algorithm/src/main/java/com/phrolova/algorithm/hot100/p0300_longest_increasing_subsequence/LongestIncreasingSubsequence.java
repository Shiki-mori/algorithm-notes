package com.phrolova.algorithm.hot100.p0300_longest_increasing_subsequence;

import java.util.Arrays;

public class LongestIncreasingSubsequence {
    // 动态规划
    /*
    状态定义：dp[i]=以nums[i]为终点的最长严格递增子序列长度
    dp[i]=max(dp[a]+1),nums[a]是小于nums[i]的数
    dp[0]=1;

    dp[i]初始值为1
    答案为 dp[] 中最大值
     */
    public int lengthOfLISDP(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        int res = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            res = Math.max(dp[i], res);
        }
        return res;
    }

    // ---------------------------------------------
    // 贪心 + 二分

    /*
    长度相同的递增子序列，结尾越小越好：结尾越小，后面越容易接上新的数。

    维护一个数组 tails：tails[k] = 所有长度为 k+1 的递增子序列中，最小的结尾。
    可以证明 tails 一定是严格递增的，所以能用二分查找。

    依次处理每个数 x：

    - 如果 x 比 tails 的最后一个数还大，说明它能接在当前最长的子序列后面，追加到 tails 末尾，长度加 1；
    - 否则，在 tails 里找到第一个 >= x 的位置，用 x 替换它。长度不变，但这个长度的子序列结尾变小了，后面更容易接。

    最后 tails 的长度就是答案。
     */
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int len = 0;
        for (int num : nums) {
            // 在tails里找第一个>=num的位置
            int left = 0;
            int right = len;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] >= num) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            // 最终left=right时退出，第一个>=num的位置为left
            // tails的有效部分为[0,len)
            // 初始设right=len。这个范围中找到的left小于len或者等于len
            // left<len:说明找到了，nums[left]比num大，用num替换tails[left]
            tails[left] = num;
            if (left == len) {
                len++;
            }
        }

        return len;
    }

    public static void main(String[] args) {
    }
}
