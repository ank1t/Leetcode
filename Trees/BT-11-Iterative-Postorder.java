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

//https://leetcode.com/problems/binary-tree-postorder-traversal/description/
class Solution {
    //2 stacks
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<Integer>();
        if(root == null) return ans;

        Stack<TreeNode> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        stack1.add(root);

        while(!stack1.isEmpty()) {
            TreeNode node = stack1.pop();
            if(node.left != null) stack1.push(node.left);
            if(node.right != null) stack1.push(node.right);
            stack2.push(node.val);
        }

        while(!stack2.isEmpty()) ans.add(stack2.pop());
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}