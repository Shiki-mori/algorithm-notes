package com.phrolova.algorithm.hot100.p0763_partition_labels;

import java.util.*;

public class PartitionLabels {
    public List<Integer> partitionLabels(String s) {
        // 每个字母最后出现的下标
        int[] last = new int[26];
        char[] str = s.toCharArray();

        for (int i = 0; i < str.length; i++) {
            last[str[i] - 'a'] = i;
        }

        List<Integer> res = new ArrayList<>();

        int start = 0;
        int end = 0;
        for (int i = 0; i < str.length; i++) {
            end = Math.max(last[str[i] - 'a'], end);
            if (i == end) {
                res.add(end - start + 1);
                start = end + 1;
            }
        }

        return res;
    }

    public static void main(String[] args) {
    }
}
