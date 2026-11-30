package com.phrolova.algorithm.hot100.p0139_word_break;

import java.util.*;

public class WordBreak {
    /*
    背包问题：将物品 字符串 装满到 s
    是否能拼到 s 的第 i 个字符：dp[i]

    递推： 枚举最后一个单词 word。设其长度为 len，需要同时满足：
        - dp[i-len]=true
        - s[i-len,i)=word
    dp[i]=dp[i-len] && s.substring(i-len,i)==word

    dp[0]=true

    答案：dp[s.length()]
     */
    public boolean wordBreak0(String s, List<String> wordDict) {
        int length = s.length();
        boolean[] dp = new boolean[length + 1];
        dp[0] = true;

        for (int i = 1; i < length + 1; i++) {
            for (String word : wordDict) {
                int len = word.length();
                if (len <= i && dp[i - len] && word.equals(s.substring(i - len, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[length];
    }

    // ------------------------------------------------
    // 修改写法

    public boolean wordBreak1(String s, List<String> wordDict) {
        /*
        boolean dp[i]
        dp[i]= dp[i-len] && s[i-len,i)==word
        dp[0]=true
         */
        int length = s.length();
        boolean[] dp = new boolean[length + 1];
        dp[0] = true;

        for (int i = 1; i < length + 1; i++) {
            for (String word : wordDict) {
                int len = word.length();
                if (len <= i && dp[i - len] && s.startsWith(word, i - len)) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[length];
    }

    // -------------------------------------------------
    // 枚举切分点，用HashSet查单词

    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];

        int maxLen = 0;
        for (String w : wordDict) {
            maxLen = Math.max(maxLen, w.length());
        }

        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = Math.max(0, i - maxLen); j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
    }
}
