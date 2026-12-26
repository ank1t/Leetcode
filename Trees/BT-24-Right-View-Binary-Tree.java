import java.util.*;

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        postOrderTraversal(root, map, 0);
        for (Integer value : map.values()) {
            ans.add(value);
        }
        return ans;
    }

    void postOrderTraversal(TreeNode node,
                            TreeMap<Integer, Integer> map,
                            int level) {
        if(node == null) return;

        map.putIfAbsent(level,node.val);
        postOrderTraversal(node.right, map, level + 1);
        postOrderTraversal(node.left, map, level + 1);
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}