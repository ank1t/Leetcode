
class Solution {
    TreeNode prev;

    public void flatten(TreeNode root) {
        return recursion(root);
    }

    void recursion(TreeNode node) {
        if(node == null) return;

        recursion(node.right);
        recursion(node.left);

        node.right = prev;
        node.left = null;
        prev = node;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}