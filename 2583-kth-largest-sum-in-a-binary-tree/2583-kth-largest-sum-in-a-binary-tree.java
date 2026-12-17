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
    Queue<Long> pq;
    public long kthLargestLevelSum(TreeNode root, int k) {
        pq = new PriorityQueue<>();
        bfs(root, k);
        if(pq.size()<k) return -1;
        return pq.poll();
               
    }
    private void bfs(TreeNode root, int k) {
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
            pq.offer(currSum);
            while(pq.size()>k) pq.remove();
        }
    }
}