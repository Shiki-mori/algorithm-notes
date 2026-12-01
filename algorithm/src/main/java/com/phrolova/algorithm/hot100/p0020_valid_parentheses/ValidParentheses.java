package com.phrolova.algorithm.hot100.p0020_valid_parentheses;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParentheses {
    public boolean isValid0(String s) {
        if (s.length() % 2 == 1) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char cur = s.charAt(i);

            if (cur == '(' || cur == '[' || cur == '{') {
                stack.push(cur);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                if (cur == ')') {
                    if (stack.pop() != '(') {
                        return false;
                    }
                } else if (cur == ']') {
                    if (stack.pop() != '[') {
                        return false;
                    }
                } else if (cur == '}') {
                    if (stack.pop() != '{') {
                        return false;
                    }
                }
            }
        }
        return stack.isEmpty();
    }

    // --------------------------------------------
    // 修改写法
    // 在遇到左括号时压入期望的右括号。则遇到右括号时仅需判断其是否等于栈顶。

    public boolean isValid(String s) {
        if (s.length() % 2 == 1) return false;
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            } else {
                if (stack.isEmpty() || c != stack.pop()) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
    }
}
