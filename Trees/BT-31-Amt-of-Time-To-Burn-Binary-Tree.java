
class Solution {

    public int amountOfTime(TreeNode root, int start) {
        Map<Integer, TreeNode> parent = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode target = getParentRelationships(root, q, parent, start);
        return getTimeToBurnTreeFromNode(target, q, parent);
    }

    private TreeNode getParentRelationships(TreeNode node,
                                            Queue<TreeNode> q,
                                            Map<Integer, TreeNode> parent,
                                            int start) {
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
            if(qNode.val == start) startNode = qNode;
        }
        return startNode;
    }

    private int getTimeToBurnTreeFromNode(TreeNode startNode,
                                          Queue<TreeNode> q,
                                          Map<Integer, TreeNode> parent) {
        Map<Integer, Boolean> visited = new HashMap<>();
        q.add(startNode);
        visited.put(startNode.val, true);

        int time = 0;

        while(!q.isEmpty()) {
            int qSize = q.size();
            boolean found = false;

            for(int i = 0;i < qSize;i++) {
                TreeNode node = q.poll();

                if(node.left != null && visited.get(node.left.val) == null) {
                    q.add(node.left);
                    visited.put(node.left.val, true);
                    found = true;
                }

                if(node.right != null && visited.get(node.right.val) == null) {
                    q.add(node.right);
                    visited.put(node.right.val, true);
                    found = true;
                }

                if(parent.get(node.val) != null &&
                        visited.get(parent.get(node.val).val) == null) {
                    q.add(parent.get(node.val));
                    visited.put(parent.get(node.val).val, true);
                    found = true;
                }
            }
            if(found) time++;
        }
        return time;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}