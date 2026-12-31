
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

    void morrisTraversal(TreeNode node) {
        TreeNode cur = node;
        while(cur != null) {
            if(cur.left != null) {
                prev = cur.left;
                while(prev.right != null) {
                    prev = prev.right;
                }
                prev.right = cur.right;
                cur.right = cur.left;
                cur.left = null;
            }
            cur = cur.right;
        }
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}