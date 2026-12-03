package com.phrolova.algorithm.hot100.p0215_kth_largest_element_in_an_array;

import java.util.PriorityQueue;
import java.util.Queue;

public class KthLargestElementInAnArray {
    // 小顶堆
    /*
    维护一个小顶堆，存储目前见过的最大的k个数
    每个数先入堆。堆的大小超过k时，弹出堆顶，即当前最小的数。
    遍历结束后，堆中为最大的k个数。堆顶为第k大的数。
     */
    public int findKthLargestMinHeap(int[] nums, int k) {
        Queue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }

    // -------------------------------------------------
    // 大顶堆
    /*
    将数组建为大顶堆，然后删除k-1次堆顶，此时堆顶为第k大
     */
    public int findKthLargestMaxHeap(int[] nums, int k) {
        Queue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));

        for (int num : nums) {
            maxHeap.offer(num);
        }

        for (int i = 0; i < k - 1; i++) {
            maxHeap.poll();
        }

        return maxHeap.peek();
    }

    // -----------------------------------------------
    // 手写大顶堆
    /*
    把数组原地建成大顶堆。
    采用下沉建堆。叶子节点已经在底层，下沉只需要考虑非叶子节点。下沉建堆复杂度O(n)，上浮建堆复杂度O(nlogn)
    为什么从后往前：保证轮到节点i时，其孩子都已经处理过，子树都已经是合法的堆。
     */

    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;

        // 下沉建堆
        for (int i = (n - 2) / 2; i >= 0; i--) {
            siftDown(nums, i, n);
        }

        // 删除堆顶
        int end = n - 1;
        for (int i = 0; i < k - 1; i++) {
            swap(nums, 0, end);
            siftDown(nums, 0, end);
            end--;
        }

        return nums[0];

    }

    // private void siftDown(int[] nums, int i, int len) {
    //     while (2 * i + 1 < len) {
    //         int j = i;
    //         if (2 * i + 2 < len) {
    //             j = nums[2 * i + 1] > nums[2 * i + 2] ? 2 * i + 1 : 2 * i + 2;
    //             j = nums[j] > nums[i] ? j : i;
    //         } else {
    //             if (nums[2 * i + 1] > nums[i]) {
    //                 j = 2 * i + 1;
    //             }
    //         }
    //         if (i == j) {
    //             break;
    //         }
    //         swap(nums, i, j);
    //         i = j;
    //     }
    // }

    private void siftDown(int[] nums, int i, int len) {
        while (2 * i + 1 < len) {
            int j = 2 * i + 1;
            if (j + 1 < len && nums[j + 1] > nums[j]) {
                j++;
            }
            if (nums[j] <= nums[i]) {
                break;
            }
            swap(nums, i, j);
            i = j;
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[j];
        nums[j] = nums[i];
        nums[i] = temp;
    }

    public static void main(String[] args) {
    }
}
