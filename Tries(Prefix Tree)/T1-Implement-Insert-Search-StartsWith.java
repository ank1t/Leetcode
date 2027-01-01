
class TrieNode {
    TrieNode[] nodes = new TrieNode[26];
    boolean flag;

    public TrieNode() { }

    boolean containsKey(char c) {
        return nodes[c - 'a'] != null;
    }

    TrieNode get(char c) {
        return nodes[c - 'a'];
    }

    void setKey(char c) {
        nodes[c - 'a'] = new TrieNode();
    }

    void setFlag(boolean _flag) {
        flag = _flag;
    }

    boolean isEnd() {
        return flag;
    }
}

class Trie {
    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.containsKey(c)) {
                node.setKey(c);
            }
            node = node.get(c);
        }
        node.setFlag(true);
    }

    public boolean search(String word) {
        TrieNode node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.containsKey(c)) {
                return false;
            }
            node = node.get(c);
        }
        return node.isEnd();
    }

    public boolean startsWith(String word) {
        TrieNode node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.containsKey(c)) {
                return false;
            }
            node = node.get(c);
        }
        return true;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}