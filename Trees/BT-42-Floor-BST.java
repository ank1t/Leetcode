import java.util.*;

class Solution {
    public int findMaxFork(Node root, int k) {
        return floor(root, k);
    }

    int floor(Node node, int x) {
        if(node == null) return -1;
        if(node.data == x) return node.data;

        if(node.data > x) return floor(node.left, x);
        else {
            int val = floor(node.right, x);
            return val == -1 ? node.data : val;
        }
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}