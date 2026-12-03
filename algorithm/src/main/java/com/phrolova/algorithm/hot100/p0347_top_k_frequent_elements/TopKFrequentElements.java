package com.phrolova.algorithm.hot100.p0347_top_k_frequent_elements;

import java.util.*;

public class TopKFrequentElements {

    // 堆存数字
    public int[] topKFrequent0(int[] nums, int k) {
        // <数字，出现次数>
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        Queue<Integer> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(map.get(a), map.get(b)));

        for (int key : map.keySet()) {
            minHeap.offer(key);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] res = new int[k];
        int i = 0;
        while (!minHeap.isEmpty()) {
            res[i++] = minHeap.poll();
        }

        return res;
    }

    // --------------------------------------------------------------
    // 堆存数组int[]{数字，频率}
    public int[] topKFrequent1(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        Queue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            minHeap.offer(new int[]{entry.getKey(), entry.getValue()});
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = minHeap.poll()[0];
        }

        return res;
    }

    // ----------------------------------------------------------
    // 桶排序
    /*
     频率最多是n，开一个数组，bucket[f]存放出现了f次的所有数字
     从高频往低频收集，直到凑够k个
     */
    public int[] topKFrequent(int[] nums, int k) {
        // 建HashMap<数字，次数>
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int n = nums.length;
        List<Integer>[] bucket = new List[n + 1];

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int times = entry.getValue();
            int num = entry.getKey();
            if (bucket[times] == null) {
                bucket[times] = new ArrayList<>();
            }
            bucket[times].add(num);
        }

        int[] res = new int[k];
        int j = 0;
        for (int i = n; i >= 1 && j < k; i--) {
            if (bucket[i] == null) continue;
            for (int num : bucket[i]) {
                res[j++] = num;
                if (j == k) break;
            }
        }
        return res;
    }

    public static void main(String[] args) {
    }
}
