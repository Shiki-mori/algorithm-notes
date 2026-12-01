# 题解：Partition Equal Subset Sum

## 思路

两个子集和相等，每个子集的和都是 sum/2。问题转换为：

能否从 nums 里选出若干个数（每个最多用一次），和正好等于 target=sum/2？

选出的数是一个子集，剩下的自动是另一个，和也是 target。这是 0/1 背包：数是物品，target 是容量，问能否恰好装满。

先排除：sum 是奇数，不可能平分，直接返回 false。

#### 二维 DP

dp[i][j]：只用前 i 个数，能否凑出和 j。

看第 i 个数 num=nums[i-1]：

- 不选：前 i-1 个数凑出 j，即 dp[i-1][j]
- 选（num<=j）：前 i-1 个数凑出剩下的 j-num，即 dp[i-1][j-num]

```
dp[i][j] = dp[i-1][j] || (j >= num && dp[i-1][j-num])
```

初始 dp[0][0]=true，不选任何数时和为 0。答案 dp[n][target]。

「选」读的是 dp[i-1]，剩下的 j-num 只能由前面的数凑，num 不会被再用一次。这就是「每个数最多用一次」。

以 nums=[1,5] 为例：

```
          j:  0  1  2  3  4  5  6
i=0           T  F  F  F  F  F  F
i=1（1）      T  T  F  F  F  F  F
i=2（1,5）    T  T  F  F  F  T  T
```

dp[2][6]：不选 5，dp[1][6]=F；选 5，剩下 1，dp[1][1]=T。结果 T，即 6=1+5。

#### 「选」写成 dp[i-1][target-j]（错误）

```java
dp[i][j] = dp[i - 1][j] || dp[i - 1][target - j];
```

target-j 是「j 离目标还差多少」，和当前的 num 无关，整个式子没用到 nums[i-1]。

i=1、j=target 时，dp[0][target-target]=dp[0][0]=true，第一行就让 dp[1][target]=true，之后靠「不选」一路传下去，凡是 sum 为偶数一律返回 true。

nums=[1,3]：target=2，凑不出，应为 false，这样写返回 true。

target-j 总在 [0, target] 内，下标不越界，所以不报错，只是结果错。

#### 压缩成一维：j 必须倒着遍历

dp[i] 只依赖 dp[i-1]，用一维数组原地更新：

```java
for (int num : nums) {
    for (int j = target; j >= num; j--) {
        dp[j] = dp[j] || dp[j - num];
    }
}
```

dp[j] 要读上一轮（还没考虑 num）的 dp[j-num]：

- 倒着遍历：dp[j-num] 比 dp[j] 下标小，这一轮还没更新，读到的是上一轮的值
- 正着遍历：dp[j-num] 这一轮已经更新过，可能已经用了 num，再用一次就是重复使用

正着遍历的反例，nums=[1]，target=3：

- dp[1]=dp[0]=true，用了一次 1
- dp[2]=dp[1]=true，dp[1] 是这一轮刚算的，1 用了两次
- dp[3]=dp[2]=true，1 用了三次，错误

#### 和完全背包对比

| | 0/1 背包（本题） | 完全背包（279、322、139） |
|---|---|---|
| 每个物品 | 最多用一次 | 无限次 |
| 二维「选」读 | dp[i-1][j-num] | dp[i][j-num] |
| 一维 j 的方向 | 从大到小 | 从小到大 |

## 复杂度

- 时间：O(n × target)，target=sum/2，最坏 200×10⁴=2×10⁶
- 空间：二维 O(n × target)，一维 O(target)

## 关键点

- 转换：两个子集和相等 ⇔ 能否选出和为 sum/2 的子集
- sum 为奇数直接返回 false，条件是 sum%2!=0，别写反
- 「选」是拿出 num 后，剩下的 j-num 交给前 i-1 个数凑，下标一定和 num 有关
- 一维写法 j 倒着遍历，保证每个数只用一次；正着遍历就变成完全背包
