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
    List<Long> sum;
    public long kthLargestLevelSum(TreeNode root, int k) {
        sum = new ArrayList<>();
        bfs(root);
        if(sum.size()<k) return -1;
        Collections.sort(sum, Collections.reverseOrder());
        return sum.get(k-1);
               
    }
    private void bfs(TreeNode root) {
        if(root == null) return;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()) {
            int size = q.size();
            long currSum = 0;
            while(size-- > 0) {
                TreeNode curr = q.poll();
                currSum += curr.val;
                if(curr.left != null) q.offer(curr.left);
                if(curr.right != null) q.offer(curr.right);
            }
            sum.add(currSum);
        }
    }
}