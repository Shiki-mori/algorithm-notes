package com.phrolova.algorithm.hot100.p0295_find_median_from_data_stream;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// -------------------------------------------------------
// 两个堆
/*
将数据分为两半，左半小，右半大，且左len=右len或左len=右len+1
插入：每一半用堆维护，左半边用大顶堆，维护最大值；右半边用小顶堆，维护最小值
中位数：len=奇数，返回左边的堆顶；len=偶数，返回左右两边堆顶的平均数
 */

public class FindMedianFromDataStream {

    private final Queue<Integer> minHeap;
    private final Queue<Integer> maxHeap;

    public FindMedianFromDataStream() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
    }

    public void addNum(int num) {
        maxHeap.offer(num);     // 先放进左半边
        minHeap.offer(maxHeap.poll());       // 把左半边的最大值移到右半边
        if (minHeap.size() > maxHeap.size()) {     // 如果右半边多了，把右半边的最小值移回左半边
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if ((maxHeap.size() + minHeap.size()) % 2 == 1) {
            return maxHeap.peek();
        } else {
            double left = maxHeap.peek();
            double right = minHeap.peek();
            return left + (right - left) / 2.0;
        }
    }

    public static void main(String[] args) {
    }
}

// ---------------------------------------------------------
// 暴力
class FindMedianFromDataStreamBrute {
    private final List<Integer> list;

    public FindMedianFromDataStreamBrute() {
        list = new ArrayList<>();
    }

    public void addNum(int num) {
        list.add(num);
    }

    public double findMedian() {
        list.sort(null);
        int size = list.size();
        if (size % 2 == 1) {
            return list.get((size - 1) / 2);
        }
        double left = list.get(size / 2 - 1);
        double right = list.get(size / 2);
        return left + (right - left) / 2;
    }
}
