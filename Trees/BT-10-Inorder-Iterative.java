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
                if(topNode == null) {
                    if(!stack.isEmpty()) {
                        topNode = stack.pop();
                    } else continue;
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