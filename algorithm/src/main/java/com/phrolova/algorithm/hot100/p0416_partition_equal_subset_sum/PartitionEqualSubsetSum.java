package com.phrolova.algorithm.hot100.p0416_partition_equal_subset_sum;

public class PartitionEqualSubsetSum {
    /*
     0/1 背包问题，和完全背包只差一点：每个数只能用一次。

    问题等价于：
    能不能从 nums 里选出若干个数（每个最多用一次），让它们的和正好等于 sum / 2？

    先排除不可能的情况：
    - 总和 sum 是奇数时，不可能平分，直接返回 false。
    - 最大的数大于 sum / 2 时，它放在哪一边都会超过一半，也可以直接返回 false。这一条不是必须的，DP 也会得出 false。
    ------------------------------------------------------------------
    状态定义： boolean dp[i][j] = 只用前 i 个数（每个最多用一次），能否凑出和 j。

    递推： 看第 i 个数 num = nums[i-1] 选还是不选：

    - 不选：前 i-1 个数要凑出 j，即 dp[i-1][j]；
    - 选（需要 num <= j）：前 i-1 个数要凑出 j - num，即 dp[i-1][j - num]。

    dp[i][j] = dp[i-1][j] || (j >= num && dp[i-1][j - num])

    这里的关键是都从 i-1 转移过来，也就是只用前面的数，所以当前这个数只会被用一次。

    初始值： dp[0][0] = true，不选任何数时和为 0。dp[0][j > 0] = false。

    答案： dp[n][target]，其中 target = sum / 2。

     */
    public boolean canPartition0(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        int n = nums.length;
        // 只用前i个数，能否加到j
        boolean[][] dp = new boolean[n + 1][target + 1];
        dp[0][0] = true;

        for (int i = 1; i < n + 1; i++) {
            int num = nums[i - 1];
            for (int j = 0; j < target + 1; j++) {
                dp[i][j] = dp[i - 1][j];
                if (num <= j) {
                    dp[i][j] = dp[i][j] || dp[i - 1][j - num];
                }
            }
        }

        return dp[n][target];
    }

    // --------------------------------------------------
    // 压缩至一维

    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum % 2 != 0)
            return false;

        int target = sum / 2;

        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
    }
}
