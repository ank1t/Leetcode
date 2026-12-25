import java.util.*;

//https://leetcode.com/problems/binary-tree-maximum-path-sum/description/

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
    public int maxPathSum(TreeNode root) {
        int[] maxSum = new int[1];
        maxSum[0] = Integer.MIN_VALUE;
        findMaxSum(root, maxSum);
        return maxSum[0];
    }

    int findMaxSum(TreeNode root, int[] maxSum) {
        if(root == null) return 0;

        int left = Math.max(0, findMaxSum(root.left, maxSum));
        int right = Math.max(0, findMaxSum(root.right, maxSum));

        maxSum[0] = Math.max(maxSum[0], left + right + root.val);

        return root.val + Math.max(left, right);
    }
}

class Scratch {
    public static void main(String[] args) {

    }
}