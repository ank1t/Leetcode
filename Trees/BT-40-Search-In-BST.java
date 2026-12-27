import java.util.*;

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        return search(root, val);
    }

    TreeNode search(TreeNode node, int val) {
        if(node == null || node.val == val) return node;

        TreeNode foundInLeftHalf = null;
        TreeNode foundInRightHalf = null;

        if(node.val > val) {
            foundInLeftHalf = search(node.left, val);
        } else {
            foundInRightHalf = search(node.right, val);
        }

        if(foundInLeftHalf == null) return foundInRightHalf;
        else if(foundInRightHalf == null) return foundInLeftHalf;
        else return null;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}