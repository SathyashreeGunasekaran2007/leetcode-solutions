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
class Solution {
    int ans = 0;
    int height(TreeNode root){
        if(root == null){
            return 0;
        }
        int Lheight = height(root.left);
        int Rheight = height(root.right);
        ans = Math.max(ans,Lheight+Rheight);//my diameter
        return 1 + Math.max(Lheight,Rheight);//return ur height to ur parent
    }
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return ans;
    }
}