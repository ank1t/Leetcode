import java.util.*;

//https://leetcode.com/problems/binary-tree-level-order-traversal/description/
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();

        if(root == null) return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()) {
            int qSize = q.size();
            ArrayList<Integer> levelNodes = new ArrayList<>();
            for(int i = 0;i < qSize;i++) {
                if(q.peek().left != null) q.offer(q.peek().left);
                if(q.peek().right != null) q.offer(q.peek().right);
                levelNodes.add(q.poll().val);
            }
            ans.add(levelNodes);
        }
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}