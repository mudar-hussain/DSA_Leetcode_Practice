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
    Map<Integer, Integer> map;
    int maxFreq = 0;
    public int[] findFrequentTreeSum(TreeNode root) {
        maxFreq = 0;
        map = new HashMap<>();
        dfs(root);
        int[] res = map.entrySet().stream()
                    .filter(e -> e.getValue() == maxFreq)
                    .mapToInt(Map.Entry::getKey)
                    .toArray();
        return res;
        
    }
    private int dfs(TreeNode root) {
        if(root == null) return 0;
        int currSum = root.val + dfs(root.left) + dfs(root.right);
        map.put(currSum, map.getOrDefault(currSum, 0)+1);
        maxFreq = Math.max(maxFreq, map.get(currSum));
        return currSum;
    }
}