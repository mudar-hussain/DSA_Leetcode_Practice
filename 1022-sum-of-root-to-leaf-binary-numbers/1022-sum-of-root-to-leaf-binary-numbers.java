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
    public int sumRootToLeaf(TreeNode root) {
        res = 0;
        dfs(root, "");
        return res;
    }
    private void dfs(TreeNode root, String binary) {
        if(root == null) return;
        if(root.left == null && root.right == null) {
            res += Integer.parseInt(binary + root.val, 2);
        }
        dfs(root.left, binary + root.val);
        dfs(root.right, binary + root.val);
    }
}