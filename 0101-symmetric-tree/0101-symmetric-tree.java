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
    public boolean f(TreeNode rootA,TreeNode rootB){
        if(rootA==null&&rootB==null) return true;
        if((rootA==null&&rootB!=null)||(rootB==null&&rootA!=null)||rootA.val!=rootB.val) return false;
        boolean a=f(rootA.left,rootB.right);
        boolean b=f(rootA.right,rootB.left);
        return a&&b;
    }
    public boolean isSymmetric(TreeNode root) {
        return f(root.left,root.right);
    }
}