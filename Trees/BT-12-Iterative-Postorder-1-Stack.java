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

        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        TreeNode lastVisited = null;

        while(current != null || !stack.isEmpty()) {
            while(current != null) {
                stack.push(current);
                current = current.left;
            }

            TreeNode topNode = stack.peek();
            if(topNode.right != lastVisited && topNode.right != null) {
                current = topNode.right;
            } else {
                ans.add(topNode.val);
                lastVisited = stack.pop();
            }
        }
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {

    }
}