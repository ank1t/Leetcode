
class Node {
    Node[] nodes = new Node[26];
    int cntEnd = 0;
    int cntPrefix = 0;

    boolean containsKey(char c) {
        return nodes[c - 'a'] != null;
    }

    void setKey(char c, Node newNode) {
        nodes[c - 'a'] = newNode;
    }

    Node getKey(char c) {
        return nodes[c - 'a'];
    }

    void increaseEnd() { cntEnd++; }

    void decreaseEnd() { cntEnd--; }

    void increasePrefix() { cntPrefix++; }

    void decreasePrefix() { cntPrefix--; }

    int getEnd() { return cntEnd; }

    int getEnd() { return cntPrefix; }
}

class Trie {
    Node root;

    public Trie() {
        root = new Node();
    }

    void insert(String word) {
        Node node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.contains(c)) {
                node.setKey(c, new Node());
            }
            node = node.getKey(c);
            node.increasePrefix();
        }
        node.increaseEnd();
    }

    int countWordsEqualTo(String word) {
        Node node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.contains(c)) {
                return 0;
            }
            node = node.getKey(c);
        }
        return node.cntEnd;
    }

    int countWordsStartingWith(String word) {
        Node node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            if(!node.contains(c)) {
                return 0;
            }
            node = node.getKey(c);
        }
        return node.cntPrefix;
    }

    void erase(String word) {

    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}