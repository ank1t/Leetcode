
//Cannot easily predict the space complexity in Tries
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
            if(!containsKey(c)) {
                node.setKey(c, new Node());
            }
            node = node.getKey();
        }

    }
}

class Solution {
    public String longestString(String[] words) {
        // code here
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}