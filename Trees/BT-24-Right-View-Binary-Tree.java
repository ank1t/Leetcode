import java.util.*;

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        postOrderTraversal(root, ans, 0);
        return ans;
    }

    void postOrderTraversal(TreeNode node,
                            List<Integer> list,
                            int level) {
        if(node == null) return;

        if(level == list.size()) list.add(node.val);
        postOrderTraversal(node.right, list, level + 1);
        postOrderTraversal(node.left, list, level + 1);
    }


}

class Scratch {
    public static void main(String[] args) {
        
    }
}