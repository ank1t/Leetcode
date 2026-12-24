import java.util.*;

//https://leetcode.com/problems/diameter-of-binary-tree/description/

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

/*
       Diameter of binary tree if the longest path between 2 nodes
       Path does not need to pass through root
 */
class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        int[] diameter = new int[1];
        findDiamOfTree(root, diameter);
        return diameter[0];
    }

    int findDiamOfTree(TreeNode root, int[] diameter) {
        if(root == null) return 0;

        int left = findDiamOfTree(root.left, diameter);
        int right = findDiamOfTree(root.right, diameter);

        diameter[0] = Math.max(diameter[0], left + right);
        return 1 + Math.max(left, right);
    }
}


class Scratch {
    public static void main(String[] args) {
        
    }
}