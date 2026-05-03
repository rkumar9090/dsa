package algo.trie;

public class Trie {

    private final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }


    // Insert a word into the trie
    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            // putIfAbsent ensures we don't overwrite an existing path
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }
        node.isEnd = true;
    }


    // Search for a complete word
    public boolean search(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return false;
            }
            node = node.children.get(c);
        }
        return node.isEnd; // Must be the end of a word
    }


    // Check if any word starts with this prefix
    public boolean startsWith(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return false;
            }
            node = node.children.get(c);
        }
        return true; // If we found the path, the prefix exists
    }

    public void insertWord(String s) {
        TrieNode node = root;
        char[] cha = s.toCharArray();
        for (int i = 0; i < cha.length; i++) {
            node.children.putIfAbsent(cha[i], new TrieNode());
            node = node.children.get(cha[i]);
        }
        node.isEnd = true;
    }

    public boolean searchWord(String s) {
        TrieNode node = root;
        for (char ch : s.toCharArray()) {
            if (!node.children.containsKey(ch)) {
                return false;
            }
            node = node.children.get(ch);
        }
        return node.isEnd;

    }
}
