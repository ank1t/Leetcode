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

class Solution {
    public boolean isSymmetric(TreeNode root) {
        return checkIfNodesAreSymmetric(root.left, root.right);
    }

    //Recursive solution
    boolean checkIfNodesAreSymmetric(TreeNode n1, TreeNode n2) {
        if(n1 == null || n2 == null) return n1 == n2;

        return n1.val == n2.val &&
                checkIfNodesAreSymmetric(n1.left, n2.right) &&
                checkIfNodesAreSymmetric(n1.right, n2.left);
    }

    public boolean isSymmetric1(TreeNode root) {
        if(root.left == null && root.right == null) return true;
        return checkIfTreeIsSymmetric(root);
    }

    //Iterative solution
    boolean checkIfTreeIsSymmetric(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()) {
            int qSize = q.size();
            ArrayList<Integer> list = new ArrayList<>();
            for(int i = 0;i < qSize;i++) {
                TreeNode node = q.poll();

                list.add(node == null ? 101 : node.val);
                if(node != null) q.offer(node.left);
                if(node != null) q.offer(node.right);
            }
            if(!checkIfIsPalindrome(list)) return false;
        }
        return true;
    }

    boolean checkIfIsPalindrome(ArrayList<Integer> list) {
        int index = 0;
        int size = list.size();

        while(index <= list.size()/2) {
            if(list.get(index) != list.get(size - 1 - index)) { return false; }
            index++;
        }
        return true;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}