package com.phrolova.algorithm.hot100.p0394_decode_string;

import java.util.ArrayDeque;
import java.util.Deque;

public class DecodeString {
    /*
    input: 3[a]2[bc]
    output: aaabcbc
    input: 3[a2[c]]
    output: accaccacc
    遍历字符串，读到数字时解析出数字num。
    读到 '[' 时，把 num 和 cur 压栈保存外层状态，然后清空进入内层；
    读到 ']' 时，弹出外层的 k 和 prev，把 cur 重复 k 次接到 prev 后面，回到外层。
     */
    public String decodeString(String s) {

        Deque<Integer> numStack = new ArrayDeque<>();
        Deque<StringBuilder> strStack = new ArrayDeque<>();

        int num = 0;
        StringBuilder cur = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (Character.isLetter(c)) {
                cur.append(c);
            } else if (c == '[') {
                numStack.push(num);
                strStack.push(cur);
                num = 0;
                cur = new StringBuilder();
            } else if (c == ']') {
                int k = numStack.pop();
                StringBuilder prev = strStack.pop();
                for (int i = 0; i < k; i++) {
                    prev.append(cur);
                }
                cur = prev;
            }
        }
        return cur.toString();
    }

    public static void main(String[] args) {
    }
}
