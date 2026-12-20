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
    public int longestZigZag(TreeNode root) {
        res = 0;
        dfs(root, 0, -1);
        return res;
    }
    private void dfs(TreeNode root, int dir, int currLen) {
        if(root == null) {
            res = Math.max(res, currLen);
            return;
        }
        currLen++;
        if(dir == 0) {
            dfs(root.left, 1, currLen);
            dfs(root.right, 0, 0);
        } else {
            dfs(root.right, 0, currLen);
            dfs(root.left, 1, 0);
        }
    }
}