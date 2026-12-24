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

//https://leetcode.com/problems/binary-tree-inorder-traversal/description/
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<Integer>();
        if(root == null) return ans;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        //L - Root - R
        while(!stack.isEmpty()) {
            if(stack.peek() != null) {
                stack.push(stack.peek().left);
            } else {
                TreeNode topNode = stack.pop();
                if(stack.isEmpty()) break;
                if(topNode == null) {
                    topNode = stack.pop();
                }
                ans.add(topNode.val);
                stack.add(topNode.right);
            }
        }
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}