import java.util.*;

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

    }

    //GFG
    Node lca(Node root, int n1, int n2) {
        // code here
        return findLCA(root, n1, n2);
    }

    public Node findLCA(Node node, int n1, int n2) {
        if(node == null || node.data == n1 || node.data == n2) return node;

        Node left = findLCA(node.left, n1, n2);
        Node right = findLCA(node.right, n1, n2);

        if(left == null) return right;
        else if(right == null) return left;
        else return node;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}