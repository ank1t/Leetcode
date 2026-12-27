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
    int index;

    Pair(TreeNode _node, int _index) {
        node = _node;
        index = _index;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        int ans = 0;
        q.offer(new Pair(root, 0));

        while (!q.isEmpty()) {
            int qSize = q.size();
            int mmin = q.peek().index;
            int first = 0;
            int last = 0;

            for (int i = 0; i < qSize; i++) {
                int cur_id = q.peek().index - mmin;
                Pair pair = q.poll();
                if (i == 0)
                    first = cur_id;
                else if (i == qSize - 1)
                    last = cur_id;

                if (pair.node.left != null) {
                    q.offer(new Pair(pair.node.left, cur_id * 2 + 1));
                }

                if (pair.node.right != null) {
                    q.offer(new Pair(pair.node.right, cur_id * 2 + 2));
                }
            }

            ans = Math.max(ans, last - first + 1);
        }
        return ans;
    }

}

class Scratch {
    public static void main(String[] args) {
        
    }
}