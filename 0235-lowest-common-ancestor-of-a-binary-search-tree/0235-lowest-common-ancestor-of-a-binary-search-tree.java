/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null||p==null||q == null){
            return null;//if left and right are null return null
        }
        if(p.val < root.val && q.val > root.val){
            return root;//if left is small and right is greater you are the root return root
        }
        if(p.val < root.val && q.val < root.val){
            return lowestCommonAncestor(root.left,p,q);//and both p and q are small then they are on the left search in left and return root
        }else if(p.val > root.val && q.val > root.val){
            return lowestCommonAncestor(root.right,p,q); //if both p and q are larget then they are on the right search in right and return right
        }
        return root;
    }
}