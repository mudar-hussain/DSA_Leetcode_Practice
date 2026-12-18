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
    int depth;
    int res;
    public int deepestLeavesSum(TreeNode root) {
        depth = 0;
        res = 0;
        dfs(root, 1);
        return res;
    }
    private void dfs(TreeNode root, int level){
        if(root == null) return;
        if(level == depth) res += root.val;
        if(level > depth) {
            depth = level;
            res = root.val;
        }
        dfs(root.left, level+1);
        dfs(root.right, level+1);
    }
}