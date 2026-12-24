import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public int maxDepth(TreeNode root) {
        return recursion(root);
    }

    int recursion(TreeNode root) {
        if(root == null) return 0;

        int left = 1 + recursion(root.left);
        int right = 1 + recursion(root.right);

        return Math.max(left, right);
    }
}

class Scratch {
    public static void main(String[] args) {

    }
}