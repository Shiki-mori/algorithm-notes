package com.phrolova.algorithm.hot100.p0152_maximum_product_subarray;

public class MaximumProductSubarray {
    public int maxProduct0(int[] nums) {
        /*
        思路：同时维护最大值和最小值

        状态定义：
        - maxDp[i] = 以 nums[i] 结尾的子数组的最大乘积
        - minDp[i] = 以 nums[i] 结尾的子数组的最小乘积

        递推： 以 nums[i] 结尾的子数组只有三种来源：

        1. nums[i] 单独一个数；
        2. 接在“以 i-1 结尾、乘积最大”的子数组后面：maxDp[i-1] * nums[i]；
        3. 接在“以 i-1 结尾、乘积最小”的子数组后面：minDp[i-1] * nums[i]。

        maxDp[i] = max(nums[i], maxDp[i-1] * nums[i], minDp[i-1] * nums[i])
        minDp[i] = min(nums[i], maxDp[i-1] * nums[i], minDp[i-1] * nums[i])

        nums[i] 是正数时，最大值来自 maxDp[i-1]；是负数时，最大值来自 minDp[i-1]。三个都放进去比较，就不用分情况讨论。

        初始值： maxDp[0] = minDp[0] = nums[0]。

        答案： 所有 maxDp[i] 中的最大值。
         */
        int length = nums.length;
        // maxDp[i]:以i结尾的子数组最大乘积
        int[] maxDp = new int[length];
        int[] minDp = new int[length];
        maxDp[0] = nums[0];
        minDp[0] = nums[0];

        int res = nums[0];
        for (int i = 1; i < length; i++) {
            maxDp[i] = Math.max(nums[i], Math.max(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i]));
            minDp[i] = Math.min(nums[i], Math.min(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i]));
            res = Math.max(res, maxDp[i]);
        }
        return res;
    }

    // --------------------------------------------------------------------
    // 空间复杂度优化

    public int maxProduct(int[] nums) {
        int length = nums.length;

        int maxDp = nums[0];
        int minDp = nums[0];

        int res = nums[0];

        for (int i = 1; i < length; i++) {
            int maxDp1 = Math.max(nums[i], Math.max(maxDp * nums[i], minDp * nums[i]));
            minDp = Math.min(nums[i], Math.min(maxDp * nums[i], minDp * nums[i]));
            maxDp = maxDp1;
            res = Math.max(maxDp1, res);
        }

        return res;
    }

    public static void main(String[] args) {
    }
}
