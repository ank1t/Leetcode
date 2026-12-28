
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(p.val > root.val && q.val < root.val ||
                p.val < root.val && q.val > root.val) return root;
        return findLCA(root, p.val, q.val);
    }

    TreeNode findLCA(TreeNode node, int p, int q) {
        if(node == null || node.val == p || node.val == q) return node;

        TreeNode left = findLCA(node.left, p, q);
        TreeNode right = findLCA(node.right, p, q);

        if(left == null) return right;
        else if(right == null) return left;
        else return node;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}