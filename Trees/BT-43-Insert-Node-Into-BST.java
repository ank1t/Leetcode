import java.util.*;

//https://leetcode.com/problems/validate-binary-search-tree/
class Solution {
    //Can also use inorder traversal and see if the list is sorted.
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    boolean validate(TreeNode node, long min, long max) {
        if(node == null) return true;
        if(node.val <= min || node.val >= max) return false;

        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}