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
    List<List<Integer>> res;
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        res = new ArrayList<>();
        dfs(root, targetSum, 0, new ArrayList());
        return res;        
    }
    private void dfs(TreeNode root, int targetSum, int currSum, List<Integer> nodes) {
        if(root == null) {
            return;
        }
        currSum += root.val;
        nodes.add(root.val);
        if(targetSum == currSum && root.left == null && root.right == null) {
            res.add(List.copyOf(nodes));
            nodes.remove(nodes.size()-1);
            return;
        }
        dfs(root.left, targetSum, currSum, nodes);
        dfs(root.right, targetSum, currSum, nodes);
        nodes.remove(nodes.size()-1);
    }
}