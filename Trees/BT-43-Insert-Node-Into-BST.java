import java.util.*;

//https://leetcode.com/problems/insert-into-a-binary-search-tree/
class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        insert(root, val);
        return root;
    }

    void insert(TreeNode node, int val) {
        if(val > node.val) {
            if(node.right == null) {
                node.right = new TreeNode(val);
                return;
            }
            insert(node.right, val);
        }
        else {
            if(node.left == null) {
                node.left = new TreeNode(val);
                return;
            }
            insert(node.left, val);
        }
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}