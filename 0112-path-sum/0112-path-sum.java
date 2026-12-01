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
    boolean res;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        res = false;
        dfs(root, targetSum, 0);
        return res;
    }
    private void dfs(TreeNode root, int target, int curr) {
        if(root == null) return;
        curr += root.val;
        if(root.left == null && root.right == null && curr == target) {
            res = true;
        }
        dfs(root.left, target, curr);
        dfs(root.right, target, curr);
    }
}