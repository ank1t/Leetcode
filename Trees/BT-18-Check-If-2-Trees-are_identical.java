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
    public boolean isSameTree(TreeNode p, TreeNode q) {

    }

    boolean check(TreeNode p, TreeNode q) {
        if(p == null || q == null) return p == q;
        if(p.val != q.val) return false;

        boolean left = check(p.left, q.left);
        if(!left) return false;
        boolean right = check(p.right, q.right);
        if(!right) return false;

        return true;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}