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
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<Integer, TreeNode> parent = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode startNode = getParentRelationships(root, q, parent, target);
        return getTimeToBurnTreeFromNode(startNode, q, parent, k);
    }

    private TreeNode getParentRelationships(TreeNode node,
                                            Queue<TreeNode> q,
                                            Map<Integer, TreeNode> parent,
                                            TreeNode target) {
        q.add(node);
        TreeNode startNode = null;
        while(!q.isEmpty()) {
            TreeNode qNode = q.poll();
            if(qNode.left != null) {
                parent.put(qNode.left.val, qNode);
                q.add(qNode.left);
            }
            if(qNode.right != null) {
                parent.put(qNode.right.val, qNode);
                q.add(qNode.right);
            }
            if(qNode.val == target.val) startNode = qNode;
        }
        return startNode;
    }

    private List<Integer> getTimeToBurnTreeFromNode(TreeNode startNode,
                                                    Queue<TreeNode> q,
                                                    Map<Integer, TreeNode> parent,
                                                    int k) {
        Map<Integer, Boolean> visited = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        q.add(startNode);
        ans.add(startNode.val);
        visited.put(startNode.val, true);

        while(!q.isEmpty() && k != 0) {
            int qSize = q.size();
            boolean found = false;
            ans.clear();

            for(int i = 0;i < qSize;i++) {
                TreeNode node = q.poll();

                if(node.left != null && visited.get(node.left.val) == null) {
                    q.add(node.left);
                    visited.put(node.left.val, true);
                    found = true;
                    ans.add(node.left.val);
                }

                if(node.right != null && visited.get(node.right.val) == null) {
                    q.add(node.right);
                    visited.put(node.right.val, true);
                    found = true;
                    ans.add(node.right.val);
                }

                TreeNode parentNode = parent.get(node.val);
                if(parentNode != null &&
                        visited.get(parentNode.val) == null) {
                    q.add(parentNode);
                    visited.put(parentNode.val, true);
                    found = true;
                    ans.add(parentNode.val);
                }
            }
            if(found) k--;
        }
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}