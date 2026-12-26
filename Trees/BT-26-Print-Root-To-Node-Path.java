import java.util.*;

class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        traverseTree(root, ans, "");
        return ans;
    }

    void traverseTree(TreeNode node,
                      List<String> list,
                      String path) {
        String newPath = path.isEmpty() ? "" + node.val : path + "->" + node.val;

        if(isLeafNode(node)) {
            list.add(newPath);
            return;
        }

        if(node.left != null) {
            traverseTree(node.left, list, newPath);
        }
        if(node.right != null) {
            traverseTree(node.right, list, newPath);
        }
    }

    boolean isLeafNode(TreeNode node) {
        return node.left == null && node.right == null;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}