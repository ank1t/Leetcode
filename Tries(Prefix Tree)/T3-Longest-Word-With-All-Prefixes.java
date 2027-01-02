class Node {
    Node[] nodes = new Node[26];
    boolean flag;

    Node() {}

    boolean containsKey(char c) {
        return nodes[c - 'a'] != null;
    }

    void setKey(char c, Node node) {
        nodes[c - 'a'] = node;
    }

    Node getKey(char c) {
        return nodes[c - 'a'];
    }

    void turnFlagOn() { flag = true; }

    boolean isFlagSet() { return flag; }

    boolean isEnd() { return flag; }
}

class Trie {
    private Node root;

    Trie() {
        root = new Node();
    }

    void insert(String word) {
        Node node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.containsKey(c)) {
                node.setKey(c, new Node());
            }
            node = node.getKey(c);
        }
        node.turnFlagOn();
    }

    boolean checkIfPrefixExists(String word) {
        Node node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.containsKey(c)) return false;
            node = node.getKey(c);
            if(!node.isEnd()) return false;
        }
        return node.isFlagSet();
    }
}

class Solution {
    public String longestString(String[] words) {
        Trie trie = new Trie();
        for(String word: words) {
            trie.insert(word);
        }
        String longest = "";
        for(String word: words) {
            if(trie.checkIfPrefixExists(word)) {
                if(longest.length() < word.length()) longest = word;
                else if(longest.length() == word.length() &&
                        longest.compareTo(word) > 0) longest = word;
            }
        }
        return longest.isEmpty() ? "" : longest;
    }
}
