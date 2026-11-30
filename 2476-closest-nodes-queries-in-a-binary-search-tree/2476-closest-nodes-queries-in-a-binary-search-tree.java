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
    TreeMap<Integer, Integer> map;
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        map = new TreeMap<>();
        List<List<Integer>> res = new ArrayList<>();
        dfs(root);
        for(int i: queries) {
            Integer low = map.containsKey(i) ? Integer.valueOf(i) : map.lowerKey(i);
            Integer high = map.containsKey(i) ? Integer.valueOf(i) : map.higherKey(i);
            res.add(Arrays.asList(low == null ? -1 : low, high == null ? -1 : high));
        }
        return res;
    }

    private void dfs(TreeNode root) {
        if(root == null) return;
        map.put(root.val, 0);
        dfs(root.left);
        dfs(root.right);
    }
}