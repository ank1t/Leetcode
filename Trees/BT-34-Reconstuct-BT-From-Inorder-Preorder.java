
//https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/description/

class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> hash = new HashMap<Integer, Integer>();
        for(int i = 0;i < inorder.length;i++) {
            hash.put(inorder[i], i);
        }
        //In inorder, 0 - hash[preoder[0]] - 1 is the left tree
        //In inorder, hash[preoder[0]] + 1 until n is the right tree
        return connectNodes(preorder, 0, preorder.length - 1,
                            inorder, 0, inorder.length - 1,
                            hash);
    }

    private TreeNode connectNodes(int[] preorder, int preStart, int preEnd,
                              int[] inorder, int inStart, int inEnd,
                              Map<Integer, Integer> hash) {
        if(inStart > inEnd || preStart > preEnd) return null;
        TreeNode root = new TreeNode(preorder[preStart]);

        int inRoot = hash.get(root.val);
        int numsLeft = inRoot - inStart;

        root.left = connectNodes(preorder, preStart + 1, preStart + numsLeft,
                                    inorder, inStart, inRoot - 1, hash);

        root.right = connectNodes(preorder, preStart + numsLeft +  1, preEnd,
                                    inorder, inRoot + 1, inEnd, hash);
        return root;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}