import java.util.*;

class Node{
    int data;
    Node left, right;
    Node(int key)
    {
        data = key;
        left = right = null;
    }
}

class Solution {
    public boolean isSumProperty(Node root) {
        return isSum(root) != -1;
    }

    int isSum(Node node) {
        if(node == null) return 0;
        if(isLeafNode(node)) return node.data;

        int left = isSum(node.left);
        int right = isSum(node.right);
        if(left == -1 || right == -1) return -1;

        return left + right == node.data ? node.data : -1;
    }

    boolean isLeafNode(Node node) {
        return node.left == null && node.right == null;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}