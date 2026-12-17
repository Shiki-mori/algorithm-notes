package com.phrolova.algorithm.hot100.p0049_group_anagrams;

import java.util.*;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams0(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] temp = str.toCharArray();
            Arrays.sort(temp);
            String key = new String(temp);
            List<String> list = map.getOrDefault(key, new ArrayList<String>());
            list.add(str);
            map.put(key, list);
        }

        return new ArrayList<>(map.values());
    }

    // -------------------------------------------
    // 计数

    public List<List<String>> groupAnagramsCounts(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {

            int[] counts = new int[26];

            int length = str.length();

            for (int i = 0; i < length; i++) {
                char ch = str.charAt(i);
                // 小写字母转到整数，需要-'a'
                counts[ch - 'a']++;
            }

            String key = Arrays.toString(counts);

            List<String> list = (map.getOrDefault(key, new ArrayList<String>()));
            list.add(str);
            map.put(key, list);
        }

        return new ArrayList<>(map.values());
    }

    // ------------------------------------------------
    // ------------------------------------------------
    // 二刷

    public List<List<String>> groupAnagrams(String[] strs) {
        /*
        计数数组作为key，value为该组的单词列表
         */
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            int[] arr = new int[26];
            for (char c : str.toCharArray()) {
                arr[c - 'a']++;
            }
            String key = Arrays.toString(arr);
            // List<String> list = map.getOrDefault(key, new ArrayList<>());
            // list.add(str);
            // map.put(key, list);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    public List<List<String>> groupAnagrams1(String[] strs) {
        /*
        排序
        map<键：排序后的字符串，值：该分组对应的字符串列表>
        */

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] s = str.toCharArray();
            Arrays.sort(s);
            String key = new String(s);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
    }
}
