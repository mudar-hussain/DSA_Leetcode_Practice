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
    public int sumNumbers(TreeNode root) {
        dfs(root, "");
        return res;        
    }
    private void dfs(TreeNode root, String currSum) {
        if(root == null) {
            return;
        }
        currSum += String.valueOf(root.val);
        if(root.left == null && root.right == null) {
            res += Integer.valueOf(currSum);
            return;
        }
        dfs(root.left, currSum);
        dfs(root.right, currSum);
    }
}