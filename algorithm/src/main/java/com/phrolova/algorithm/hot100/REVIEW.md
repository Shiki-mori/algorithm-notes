# 热题 100 二刷记录

| 标记 | 含义 | 之后怎么做 |
| --- | --- | --- |
| A | 独立写出，基本一次通过 | 这一轮不用再看 |
| B | 思路对，但有 bug、超时或看了提示 | 7 天后重做 |
| C | 没思路或看了题解 | 第 2 天重做，之后隔 7 天再做一次 |
| - | 第一遍还没做 | 二刷到对应专题时补上 |

- 不看旧代码，从空白写，限时 20～25 分钟，写完再和第一版对比。
- 卡点写具体的错因，例如“一维压缩忘了每行更新 `dp[0]=i`”；A 可以不写。
- 日期写成 `12-17`。重做后更新原来那一行，不另起新行。
- 每天先做到期的 B 和 C，再按专题推进。

## 哈希

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [1 两数之和](p0001_two_sum/) | 12-17 | C | 返回时用 `map.get(nums[i])` 取当前下标，重复元素会被后面的下标覆盖，`[3,3]` 得到 `[1,1]`，应直接返回 `i`；没想到边查边存的一次遍历 | 12-18 |
| [49 字母异位词分组](p0049_group_anagrams/) | 12-17 | C | 没想清 map 存什么，把计数数组当成 value（应为 key=`Arrays.toString(计数)`，value=该组单词列表）；误以为 `getOrDefault` 会把默认值存进 map | 12-18 |
| [128 最长连续序列](p0128_longest_consecutive_sequence/) | |  | | |

## 双指针

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [283 移动零](p0283_move_zeroes/) | |  | | |
| [11 盛最多水的容器](p0011_container_with_most_water/) | |  | | |
| [15 三数之和](p0015_3sum/) | |  | | |
| [42 接雨水](p0042_trapping_rain_water/) | |  | | |

## 滑动窗口

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [3 无重复字符的最长子串](p0003_longest_substring_without_repeating_characters/) | |  | | |
| [438 找到字符串中所有字母异位词](p0438_find_all_anagrams_in_a_string/) | |  | | |

## 子串

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [560 和为 K 的子数组](p0560_subarray_sum_equals_k/) | |  | | |
| [239 滑动窗口最大值](p0239_sliding_window_maximum/) | |  | | |
| [76 最小覆盖子串](p0076_minimum_window_substring/) | | - | | |

## 普通数组

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [53 最大子数组和](p0053_maximum_subarray/) | |  | | |
| [56 合并区间](p0056_merge_intervals/) | |  | | |
| [189 轮转数组](p0189_rotate_array/) | |  | | |
| [238 除自身以外数组的乘积](p0238_product_of_array_except_self/) | |  | | |
| [41 缺失的第一个正数](p0041_first_missing_positive/) | | - | | |

## 矩阵

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [73 矩阵置零](p0073_set_matrix_zeroes/) | |  | | |
| [54 螺旋矩阵](p0054_spiral_matrix/) | |  | | |
| [48 旋转图像](p0048_rotate_image/) | |  | | |
| [240 搜索二维矩阵 II](p0240_search_a_2d_matrix_ii/) | | - | | |

## 链表

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [160 相交链表](p0160_intersection_of_two_linked_lists/) | |  | | |
| [206 反转链表](p0206_reverse_linked_list/) | |  | | |
| [234 回文链表](p0234_palindrome_linked_list/) | |  | | |
| [141 环形链表](p0141_linked_list_cycle/) | |  | | |
| [142 环形链表 II](p0142_linked_list_cycle_ii/) | |  | | |
| [21 合并两个有序链表](p0021_merge_two_sorted_lists/) | |  | | |
| [2 两数相加](p0002_add_two_numbers/) | |  | | |
| [19 删除链表的倒数第 N 个结点](p0019_remove_nth_node_from_end_of_list/) | |  | | |
| [24 两两交换链表中的节点](p0024_swap_nodes_in_pairs/) | |  | | |
| [25 K 个一组翻转链表](p0025_reverse_nodes_in_k_group/) | | - | | |
| [138 随机链表的复制](p0138_copy_list_with_random_pointer/) | |  | | |
| [148 排序链表](p0148_sort_list/) | |  | | |
| [23 合并 K 个升序链表](p0023_merge_k_sorted_lists/) | | - | | |
| [146 LRU 缓存](p0146_lru_cache/) | |  | | |

## 二叉树

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [94 二叉树的中序遍历](p0094_binary_tree_inorder_traversal/) | |  | | |
| [104 二叉树的最大深度](p0104_maximum_depth_of_binary_tree/) | |  | | |
| [226 翻转二叉树](p0226_invert_binary_tree/) | |  | | |
| [101 对称二叉树](p0101_symmetric_tree/) | |  | | |
| [543 二叉树的直径](p0543_diameter_of_binary_tree/) | |  | | |
| [102 二叉树的层序遍历](p0102_binary_tree_level_order_traversal/) | |  | | |
| [108 将有序数组转换为二叉搜索树](p0108_convert_sorted_array_to_binary_search_tree/) | |  | | |
| [98 验证二叉搜索树](p0098_validate_binary_search_tree/) | |  | | |
| [230 二叉搜索树中第 K 小的元素](p0230_kth_smallest_element_in_a_bst/) | | - | | |
| [199 二叉树的右视图](p0199_binary_tree_right_side_view/) | |  | | |
| [114 二叉树展开为链表](p0114_flatten_binary_tree_to_linked_list/) | |  | | |
| [105 从前序与中序遍历序列构造二叉树](p0105_construct_binary_tree_from_preorder_and_inorder_traversal/) | |  | | |
| [437 路径总和 III](p0437_path_sum_iii/) | |  | | |
| [236 二叉树的最近公共祖先](p0236_lowest_common_ancestor_of_a_binary_tree/) | | - | | |
| [124 二叉树中的最大路径和](p0124_binary_tree_maximum_path_sum/) | | - | | |

## 图论

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [200 岛屿数量](p0200_number_of_islands/) | |  | | |
| [994 腐烂的橘子](p0994_rotting_oranges/) | |  | | |
| [207 课程表](p0207_course_schedule/) | |  | | |
| [208 实现 Trie (前缀树)](p0208_implement_trie_prefix_tree/) | |  | | |

## 回溯

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [46 全排列](p0046_permutations/) | |  | | |
| [78 子集](p0078_subsets/) | |  | | |
| [17 电话号码的字母组合](p0017_letter_combinations_of_a_phone_number/) | |  | | |
| [39 组合总和](p0039_combination_sum/) | |  | | |
| [22 括号生成](p0022_generate_parentheses/) | |  | | |
| [79 单词搜索](p0079_word_search/) | |  | | |
| [131 分割回文串](p0131_palindrome_partitioning/) | |  | | |
| [51 N 皇后](p0051_n_queens/) | | - | | |

## 二分查找

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [35 搜索插入位置](p0035_search_insert_position/) | |  | | |
| [74 搜索二维矩阵](p0074_search_a_2d_matrix/) | |  | | |
| [34 在排序数组中查找元素的第一个和最后一个位置](p0034_find_first_and_last_position_of_element_in_sorted_array/) | |  | | |
| [33 搜索旋转排序数组](p0033_search_in_rotated_sorted_array/) | |  | | |
| [153 寻找旋转排序数组中的最小值](p0153_find_minimum_in_rotated_sorted_array/) | |  | | |
| [4 寻找两个正序数组的中位数](p0004_median_of_two_sorted_arrays/) | | - | | |

## 栈

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [20 有效的括号](p0020_valid_parentheses/) | |  | | |
| [155 最小栈](p0155_min_stack/) | |  | | |
| [394 字符串解码](p0394_decode_string/) | |  | | |
| [739 每日温度](p0739_daily_temperatures/) | |  | | |
| [84 柱状图中最大的矩形](p0084_largest_rectangle_in_histogram/) | |  | | |

## 堆

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [215 数组中的第K个最大元素](p0215_kth_largest_element_in_an_array/) | |  | | |
| [347 前 K 个高频元素](p0347_top_k_frequent_elements/) | |  | | |
| [295 数据流的中位数](p0295_find_median_from_data_stream/) | |  | | |

## 贪心算法

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [121 买卖股票的最佳时机](p0121_best_time_to_buy_and_sell_stock/) | |  | | |
| [55 跳跃游戏](p0055_jump_game/) | |  | | |
| [45 跳跃游戏 II](p0045_jump_game_ii/) | |  | | |
| [763 划分字母区间](p0763_partition_labels/) | |  | | |

## 动态规划

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [70 爬楼梯](p0070_climbing_stairs/) | |  | | |
| [118 杨辉三角](p0118_pascals_triangle/) | |  | | |
| [198 打家劫舍](p0198_house_robber/) | |  | | |
| [279 完全平方数](p0279_perfect_squares/) | |  | | |
| [322 零钱兑换](p0322_coin_change/) | |  | | |
| [139 单词拆分](p0139_word_break/) | |  | | |
| [300 最长递增子序列](p0300_longest_increasing_subsequence/) | |  | | |
| [152 乘积最大子数组](p0152_maximum_product_subarray/) | |  | | |
| [416 分割等和子集](p0416_partition_equal_subset_sum/) | |  | | |
| [32 最长有效括号](p0032_longest_valid_parentheses/) | | - | | |

## 多维动态规划

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [62 不同路径](p0062_unique_paths/) | |  | | |
| [64 最小路径和](p0064_minimum_path_sum/) | |  | | |
| [5 最长回文子串](p0005_longest_palindromic_substring/) | |  | | |
| [1143 最长公共子序列](p1143_longest_common_subsequence/) | |  | | |
| [72 编辑距离](p0072_edit_distance/) | |  | | |

## 技巧

| 题目 | 二刷 | 结果 | 卡点（一句话） | 下次复习 |
| --- | --- | --- | --- | --- |
| [136 只出现一次的数字](p0136_single_number/) | |  | | |
| [169 多数元素](p0169_majority_element/) | | - | | |
| [75 颜色分类](p0075_sort_colors/) | | - | | |
| [31 下一个排列](p0031_next_permutation/) | | - | | |
| [287 寻找重复数](p0287_find_the_duplicate_number/) | | - | | |
