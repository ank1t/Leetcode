
//https://www.geeksforgeeks.org/problems/largest-bst/1

class Tuple {
    int size;
    int max;
    int min;

    Tuple(int _size, int _max, int _min) {
        size = _size;
        max = _max;
        min = _min;
    }
}

class Solution {
    public int largestBst(Node root) {
        // code here
        return findLargestBST(root).size;
    }

    Tuple findLargestBST(Node node) {
        if(node == null) return new Tuple(0, Integer.MIN_VALUE, Integer.MAX_VALUE);

        Tuple right = findLargestBST(node.right);
        Tuple left = findLargestBST(node.left);

        if(node.data > left.max && node.data < right.min)
            return new Tuple(left.size + right.size + 1,
                    Math.max(node.data, right.max), Math.min(node.data, left.min));
        else return new Tuple(Math.max(left.size, right.size),
                Integer.MAX_VALUE,
                Integer.MIN_VALUE);
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}