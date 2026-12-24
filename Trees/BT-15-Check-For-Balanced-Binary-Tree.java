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
    public boolean isBalanced(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        getTreeNodes(root, stack);

        while(!stack.isEmpty()) {
            TreeNode node = stack.pop();
            int left = getHeightOfTree(node.left);
            int right = getHeightOfTree(node.right);

            if(Math.abs(left - right) > 1) return false;
        }
        return true;
    }

    void getTreeNodes(TreeNode root, Stack<TreeNode> stack) {
        if(root == null) return;

        stack.push(root);
        getTreeNodes(root.left, stack);
        getTreeNodes(root.right, stack);
    }

    int getHeightOfTree(TreeNode root) {
        if(root == null) return 0;

        int left = 1 + getHeightOfTree(root.left);
        int right = 1 + getHeightOfTree(root.right);

        return Math.max(left, right);
    }

    public boolean isBalanced1(TreeNode root) {
        if(root == null) return true;
        return getHeightofBT(root) != -1;
    }

    int getHeightofBT(TreeNode root) {
        if(root == null) return 0;

        int left = getHeightofBT(root.left);
        if(left == -1) return -1;
        int right = getHeightofBT(root.right);
        if(right == -1) return -1;

        if(Math.abs(left - right) > 1) return -1;

        return Math.max(left, right) + 1;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}