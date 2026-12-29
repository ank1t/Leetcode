

class Solution {
    public TreeNode bstFromPreorder(int[] preorder) {
        if(preorder.length == 1) return new TreeNode(preorder[0]);
        return buildTree(preorder, Integer.MAX_VALUE, new int[]{0});
    }

    TreeNode buildTree(int[] nodes, int bound, int[] i) {
        if(i[0] == nodes.length || nodes[i[0]] > bound) return null;
        TreeNode newNode = new TreeNode(nodes[i[0]++]);
        newNode.left = buildTree(nodes, newNode.val, i);
        newNode.right = buildTree(nodes, bound, i);
        return newNode;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}