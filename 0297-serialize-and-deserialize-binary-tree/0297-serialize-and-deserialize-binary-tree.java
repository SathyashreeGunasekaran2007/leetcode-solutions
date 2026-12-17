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
        if(root == null) return "";
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root); //add the root to the queue
        StringBuilder sb = new StringBuilder();
        while(!q.isEmpty()){
            TreeNode temp = q.poll();//Poll the root from the queue
            if(temp == null){
                sb.append("null ");
                continue;
            }
            sb.append(temp.val).append(" ");
            q.add(temp.left);//the root is polled and add the left and right to the queue
            q.add(temp.right);
        }
        return sb.toString();  
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data==null || data.isEmpty()){
            return null;
        }
        String[] arr = data.split(" ");
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(arr[0])); //Convert string to int add the 0th index to the tree
        q.add(root);//if anyone added in tree it must also be added in queue
        int i = 1;//start from first index
        while(!q.isEmpty() && i < arr.length){//until the array has elements
            TreeNode temp = q.poll();//poll the root
            if(arr[i].equals("null")){
                temp.left = null;
            }else{
                temp.left = new TreeNode(Integer.parseInt(arr[i]));//add the left child to it
                q.add(temp.left);
            }
            i++;
            if(i < arr.length){
                if(arr[i].equals("null")){
                    temp.right = null;
                }else{
                    temp.right = new TreeNode(Integer.parseInt(arr[i]));//add the right child to it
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