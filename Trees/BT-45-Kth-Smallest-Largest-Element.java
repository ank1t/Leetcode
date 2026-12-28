
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int[] cnt = new int[1];
        cnt[0] = k;
        return findElement(root, cnt).val;
    }

    TreeNode findElement(TreeNode node, int[] cnt) {
        if(node == null) return node;

        TreeNode left = findElement(node.left, cnt);
        if(left != null) return left;
        cnt[0]--;
        if(cnt[0] == 0) {
            return node;
        }
        return findElement(node.right, cnt);
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}