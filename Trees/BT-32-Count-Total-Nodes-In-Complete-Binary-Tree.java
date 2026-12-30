

class Solution {
    public int countNodes(TreeNode root) {
        if(root == null) return 0;

        int left = getHeightOfLeftTree(root.left);
        int right = getHeightOfRightTree(root.right);

        if(left == right) return (2<<left) - 1;

        return countNodes(root.left) + countNodes(root.right) + 1;
    }

    int getHeightOfLeftTree(TreeNode left) {
        int count = 0;
        while(left != null) {
            count++;
            left = left.left;
        }
        return count;
    }

    int getHeightOfRightTree(TreeNode right) {
        int count = 0;
        while(right != null) {
            count++;
            right = right.right;
        }
        return count;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}