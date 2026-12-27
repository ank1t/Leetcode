import java.util.*;

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        return search(root, val);
    }

    TreeNode search(TreeNode node, int val) {
        if(node == null || node.val == val) return node;

        if(node.val > val) {
            return search(node.left, val);
        } else {
            return search(node.right, val);
        }
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}