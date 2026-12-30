
class Solution {
    TreeNode first;
    TreeNode prev;
    TreeNode middle;
    TreeNode last;

    public void recoverTree(TreeNode root) {
        prev = new TreeNode(Integer.MIN_VALUE);
        inorder(root);
        if(first != null && last != null) {
            int t = first.val;
            first.val = last.val;
            last.val = t;
        } else if(first != null && middle != null) {
            int t = first.val;
            first.val = middle.val;
            middle.val = t;
        }
    }

    void inorder(TreeNode node) {
        if(node == null) return;

        inorder(node.left);
        if(prev != null && node.val < prev.val) {
            if(first == null) {
                first = prev;
                middle = node;
            } else {
                last = node;
            }
        }
        prev = node;
        inorder(node.right);
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}