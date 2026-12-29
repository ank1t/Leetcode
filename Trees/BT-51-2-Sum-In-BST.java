
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class BSTIterator {
    private Stack<TreeNode> stack = new Stack<>();
    private boolean isAsc;

    public BSTIterator(TreeNode root, boolean _isAsc) {
        isAsc = _isAsc;
        pushAll(root);
    }

    public int next() {
        TreeNode node = stack.pop();
        if(isAsc) pushAll(node.right);
        else pushAll(node.left);
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushAll(TreeNode node) {
        while(node != null) {
            stack.push(node);
            if(isAsc) node = node.left;
            else node = node.right;
        }
    }
}

class Solution {
    public boolean findTarget(TreeNode root, int k) {
        BSTIterator l = new BSTIterator(root, true);
        BSTIterator r = new BSTIterator(root, false);

        int i = l.next();
        int j = r.next();

        while(i < j) {
            if(i + j == k) return true;
            if(i + j > k) j = r.next();
            else i = l.next();
        }
        return false;
    }
}

class Solution {

}
class Scratch {
    public static void main(String[] args) {
        
    }
}