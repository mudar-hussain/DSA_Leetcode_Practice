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
    public class Res {
        TreeNode root;
        int depth;
        Res(TreeNode root, int depth) {
            this.root = root;
            this.depth = depth;
        }
    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return dfs(root).root;
    }
    private Res dfs(TreeNode root) {
        if(root == null) return new Res(root, 0);
        Res left = dfs(root.left);
        Res right = dfs(root.right);
        if(left.depth > right.depth) {
            return new Res(left.root, left.depth+1);
        } else if(left.depth < right.depth) {
            return new Res(right.root, right.depth+1);
        } else {
            return new Res(root, left.depth+1);
        }

    }
}