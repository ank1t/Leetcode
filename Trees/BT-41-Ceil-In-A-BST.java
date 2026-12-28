import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        left = right = null;
    }
}

class Solution {
    int findCeil(Node root, int x) {
        // code here
        return ceil(root, x);
    }

    int ceil(Node node, int x) {
        if(node == null) return -1;
        if(node.data == x) return node.data;

        if(node.data > x) {
            int val = ceil(node.left, x);
            return val == -1 ? node.data: val;
        }
        return ceil(node.right, x);
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}