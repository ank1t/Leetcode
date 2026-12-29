
class Solution {
    public int inOrderSuccessor(Node root, Node k) {
        Node successor = null;

        while(root != null) {
            if(k.data >= root.data) root = root.right;
            else {
                successor = root;
                root = root.left;
            }
        }
        return successor == null ? - 1 : successor.data;
    }
}
class Scratch {
    public static void main(String[] args) {
        
    }
}