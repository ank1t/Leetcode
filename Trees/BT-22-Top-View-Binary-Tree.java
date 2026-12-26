import java.util.*;

//https://www.geeksforgeeks.org/problems/top-view-of-binary-tree/1
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}

class Pair {
    Node node;
    int row;

    Pair(Node _node, int _row) {
        node = _node;
        row = _row;
    }
}

class Solution {
    public ArrayList<Integer> topView(Node root) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();

        Queue<Pair> q = new LinkedList<>();
        TreeMap<Integer, Integer> map = new TreeMap<>();
        q.offer(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair pair = q.poll();

            map.putIfAbsent(pair.row, pair.node.data);

            if(pair.node.left != null) {
                q.offer(new Pair(pair.node.left, pair.row - 1));
            }
            if(pair.node.right != null) {
                q.offer(new Pair(pair.node.right, pair.row + 1));
            }
        }

        for(Integer value: map.values()) {
            ans.add(value);
        }
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}