import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Tuple {
    TreeNode node;
    int row;
    int col;

    Tuple(TreeNode _node, int _row, int _col) {
        node = _node;
        row = _row;
        col = _col;
    }
}

class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;

        Queue<Tuple> q = new LinkedList<>();
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        q.offer(new Tuple(root, 0, 0));

        while(!q.isEmpty()) {
            Tuple tuple = q.poll();

            if(!map.containsKey(tuple.row)) {
                map.put(tuple.row, new TreeMap<>());
            }
            if(!map.get(tuple.row).containsKey(tuple.col)) {
                map.get(tuple.row).put(tuple.col, new PriorityQueue<>());
            }
            map.get(tuple.row).get(tuple.col).offer(tuple.node.val);

            if(tuple.node.left != null) {
                q.offer(new Tuple(tuple.node.left, tuple.row - 1, tuple.col + 1));
            }
            if(tuple.node.right != null) {
                q.offer(new Tuple(tuple.node.right, tuple.row + 1, tuple.col + 1));
            }
        }

        for(TreeMap<Integer, PriorityQueue<Integer>> ys: map.values()) {
            ans.add(new ArrayList<>());
            for(PriorityQueue<Integer> nodes: ys.values()) {
                while(!nodes.isEmpty()) {
                    ans.get(ans.size() - 1).add(nodes.poll());
                }
            }
        }
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}