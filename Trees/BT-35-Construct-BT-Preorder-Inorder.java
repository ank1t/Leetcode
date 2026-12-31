
class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0;i < inorder.length;i++) map.add(inorder[i], i);

        return connectNodes(inorder, 0, inorder.length - 1,
                    postorder, 0, postorder.length - 1,
                    map);
    }

    TreeNode connectNodes(int[] inorder, int ii, int ij,
                          int[] postorder, int pi, int pj,
                          Map<Integer, Integer> map) {
        if(ii > ij || pi > pj) return null;
        TreeNode root = new TreeNode(postorder[pj]);

        int inRoot = map.get(postorder[pj]);
        int numsLeft = inRoot - ii;
        root.left = connectNodes(inorder, ii, inRoot - 1,
                                postorder, pi, pi + numsLeft - 1,
                                map);
        root.right = connectNodes(inorder, inRoot + 1, ij,
                                    postorder, pi + numsLeft, pj - 1,
                                    map);
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}