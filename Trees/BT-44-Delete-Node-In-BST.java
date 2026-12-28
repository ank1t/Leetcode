import java.util.*;

//https://leetcode.com/problems/delete-node-in-a-bst/description/
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return root;
        else if(root.val == key) return helper(root);
        else {
            TreeNode dummy = root;
            while(root != null) {
                if(root.val > key) {
                    if(root.left != null && root.left.val == key) {
                        root.left = helper(root.left);
                        break;
                    }
                    root = root.left;
                } else {
                    if(root.right != null && root.right.val == key) {
                        root.right = helper(root.right);
                        break;
                    }
                    root = root.right;
                }
            }
            return dummy;
        }
    }

    TreeNode helper(TreeNode node) {
        if(node.left == null) return node.right;
        else if(node.right == null) return node.left;
        else {
            TreeNode rightSubtree = node.right;
            TreeNode lastRightInLeftTree = findLastRight(root.left);
            lastRightInLeftTree.right = righSubtree;
            return node.left;
        }
    }

    TreeNode findLastRight(TreeNode node) {
        while(node.right != null) node = node.right;
        return node;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}