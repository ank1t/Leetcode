import java.util.*;

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        return search(root, val);
    }

    TreeNode search(TreeNode node, int val) {
        if(node == null || node.val == val) return node;

        TreeNode result = null;

        if(node.val > val) {
            result = search(node.left, val);
        } else {
            result = search(node.right, val);
        }

        return result;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}