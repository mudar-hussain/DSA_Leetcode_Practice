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
    int res;
    public int sumEvenGrandparent(TreeNode root) {
        res = 0;
        dfs(root, false);
        return res;        
    }
    private void dfs(TreeNode root, boolean isGrandParent) {
        if(root == null) return;
        if(root.left != null) {
            if(isGrandParent) res += root.left.val;
            if(root.val % 2 == 0) {
                dfs(root.left, true);
            } else {
                dfs(root.left, false);
            }
        } 
        if(root.right != null) {
            if(isGrandParent) res += root.right.val;
            if(root.val % 2 == 0) {
                dfs(root.right, true);
            } else {
                dfs(root.right, false);
            }
        } 
    }
}