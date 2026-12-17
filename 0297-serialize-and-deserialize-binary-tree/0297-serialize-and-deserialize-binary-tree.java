/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        String s ="";
        while(!q.isEmpty()){
            TreeNode temp = q.poll();
            if(temp==null){
                s+="# ";
                continue;
            }
            s += String.valueOf(temp.val) + " ";
            q.add(temp.left);
            q.add(temp.right);
        }
        System.out.println(s);
        return s;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(" ");
        if(arr[0].equals("#")) return null; 
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        q.add(root);
        int i = 1;
        while(i<arr.length){
            TreeNode temp = q.poll();
            if(arr[i].equals("#")){
                temp.left = null;
            }
            else{
                temp.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(temp.left);
            }
            i++;
            if(i<arr.length){
                if(arr[i].equals("#")){
                    temp.right = null;
                }
                else{
                    temp.right = new TreeNode(Integer.parseInt(arr[i]));
                    q.add(temp.right);
                }
                i++;
            }
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));