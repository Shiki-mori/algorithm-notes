package com.phrolova.algorithm.hot100.p0017_letter_combinations_of_a_phone_number;

import java.util.*;

public class LetterCombinationsOfAPhoneNumber {
    private static final String[] MAPPING = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };
    private final List<String> res = new ArrayList<>();
    private final StringBuilder path = new StringBuilder();

    public List<String> letterCombinations(String digits) {
        backtrack(digits, 0);
        return res;
    }

    private void backtrack(String digits, int i) {
        if (i == digits.length()) {
            res.add(path.toString());
            return;
        }
        String letters = MAPPING[digits.charAt(i) - '0'];
        for (char c : letters.toCharArray()) {
            path.append(c);
            backtrack(digits, i + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }

    public static void main(String[] args) {

    }
}
