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
    int ans = Integer.MIN_VALUE;
    int pathSum(TreeNode root){
        if(root == null){
            return 0;
        }
        int L = Math.max(0,pathSum(root.left));//if the left is negative make it as 0 
        int R = Math.max(0,pathSum(root.right));//if the right is negative make it as 0
        ans = Math.max(ans,L+R+root.val);
        return root.val + Math.max(L,R);
    }
    public int maxPathSum(TreeNode root) {
        pathSum(root);
        return ans;
    }
}