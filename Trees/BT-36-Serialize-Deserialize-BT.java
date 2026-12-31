
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null)
            return "";
        String ans = "";

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node == null) {
                ans += "#,";
                continue;
            }
            ans += node.val + ",";
            q.add(node.left);
            q.add(node.right);
        }
        return ans;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.isEmpty())
            return null;

        Queue<TreeNode> q = new LinkedList<>();
        String[] chars = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(chars[0]));
        q.add(root);
        int index = 1;
        for(int i = 1;i < chars.length;i++) {
            TreeNode node = q.poll();
            if(!chars[i].equals("#")) {
                TreeNode left = new TreeNode((int)Integer.parseInt(chars[i]));
                node.left = left;
                q.add(left);
            }
            if(!chars[++i].equals("#")) {
                TreeNode right = new TreeNode((int)Integer.parseInt(chars[i]));
                node.right = right;
                q.add(right);
            }

        }
        return root;
    }
}

class Scratch {
    public static void main(String[] args) {
        
    }
}