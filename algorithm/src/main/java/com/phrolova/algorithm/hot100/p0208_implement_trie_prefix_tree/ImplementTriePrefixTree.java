package com.phrolova.algorithm.hot100.p0208_implement_trie_prefix_tree;

public class ImplementTriePrefixTree {

    // 字母不存在节点里，而是存在 children 的下标里：children[c - 'a']
    private static class Node {
        Node[] children = new Node[26];
        boolean isEnd; // 是否有一个完整单词在这里结束
    }

    private final Node root = new Node();

    public ImplementTriePrefixTree() {
    }

    public void insert(String word) {
        Node node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Node(); // 路不存在就新建
            }
            node = node.children[idx];           // 往下走一层
        }
        node.isEnd = true;                       // 走完整个单词，标记结尾
    }

    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.isEnd;       // 要走得通，并且是一个完整单词的结尾
    }

    public boolean startsWith(String prefix) {
        return find(prefix) != null;             // 能走通就说明有单词以它开头
    }

    // 沿着 s 往下走，返回停下的节点；中途走不通返回 null
    private Node find(String s) {
        Node node = root;
        for (char c : s.toCharArray()) {
            node = node.children[c - 'a'];
            if (node == null) {
                return null;
            }
        }
        return node;
    }

    public static void main(String[] args) {
        ImplementTriePrefixTree trie = new ImplementTriePrefixTree();
        trie.insert("apple");
        System.out.println(trie.search("apple"));   // true
        System.out.println(trie.search("app"));     // false
        System.out.println(trie.startsWith("app")); // true
        trie.insert("app");
        System.out.println(trie.search("app"));     // true
    }
}
