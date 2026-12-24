import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Pair {
    TreeNode node;
    int val;
    Pair(TreeNode node, int val) {
        this.node = node;
        this.val = val;
    }
}

//https://www.geeksforgeeks.org/dsa/preorder-postorder-and-inorder-traversal-of-a-binary-tree-using-a-single-stack/
class Solution {
    //O(3N)
    public List<List<Integer>> printInorderPreorderPostorder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;

        List<Integer> preorder = new ArrayList<>();
        List<Integer> inorder = new ArrayList<>();
        List<Integer> postorder = new ArrayList<>();
        Stack<Pair> stack = new Stack<>();
        stack.push(new Pair(root, 1));

        while(!stack.isEmpty()) {
            Pair pair = stack.peek();
            if(pair.val == 1) {
                preorder.add(pair.node.val);
                pair.val++;
                if(pair.node.left != null) stack.push(new Pair(pair.node.left, 1));
            } else if(pair.val == 2) {
                inorder.add(pair.node.val);
                pair.val++;
                //Important: Whenever a new pair is inserted into the stack, the val is always 1.
                if(pair.node.right != null) stack.push(new Pair(pair.node.right, 1));
            } else {
                postorder.add(pair.node.val);
                stack.pop();
            }
        }
        ans.add(preorder);
        ans.add(inorder);
        ans.add(postorder);
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}