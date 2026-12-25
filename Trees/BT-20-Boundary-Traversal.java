import java.util.*;

//https://www.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1
//https://leetcode.com/problems/boundary-of-binary-tree/description/

class Node {
    int data;
    Node left;
    Node right;
    Node() {}
    Node(int val) { this.val = val; }
    Node(int val, Node left, Node right) {
        this.data = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public ArrayList<Integer> boundaryTraversal(Node root) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        if(!isLeafNode(root)) ans.add(root.data);

        getLeftBoundaryNodes(root.left, ans);
        getLeafNodes(root, ans);
        getRightBoundaryNodes(root.right, ans);
        return ans;
    }

    void getLeftBoundaryNodes(Node node, ArrayList<Integer> list) {
        if(node == null) return;

        while(node != null) {
            if(isLeafNode(node)) return;
            list.add(node.data);
            if(node.left != null) node = node.left;
            else if(node.right != null) node = node.right;
        }
    }

    void getRightBoundaryNodes(Node node, ArrayList<Integer> list) {
        if(node == null) return;
        Stack<Integer> stack = new Stack<>();

        while(node != null) {
            if(isLeafNode(node)) break;
            stack.push(node.data);
            if(node.right != null) node = node.right;
            else node = node.left;
        }

        while(!stack.isEmpty()) {
            list.add(stack.pop());
        }
    }

    void getLeafNodes(Node node, ArrayList<Integer> list) {
        preOrderTraversalToGetLeafNodes(node, list);
    }

    void preOrderTraversalToGetLeafNodes(Node node, ArrayList<Integer> list) {
        if(node == null) return;
        if(isLeafNode(node)) list.add(node.data);
        preOrderTraversalToGetLeafNodes(node.left, list);
        preOrderTraversalToGetLeafNodes(node.right, list);
    }

    boolean isLeafNode(Node node) {
        return node.left == null && node.right == null;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}