/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    TreeNode res = null;
    Map<TreeNode, Boolean> pmap;
    Map<TreeNode, Boolean> qmap;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        pmap = new HashMap<>();
        qmap = new HashMap<>();
        solve(root, p, q);
        return res;
    }
    private void solve(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || res != null) return;
        Boolean isPLeftPresent = isPPresent(root.left, p);
        Boolean isPRightPresent = isPPresent(root.right, p);
        Boolean isQLeftPresent = isQPresent(root.left, q);
        Boolean isQRightPresent = isQPresent(root.right, q);
        if(root.val == p.val && (isQLeftPresent || isQRightPresent)) {
            res = root;
            return;
        } else if (root.val == q.val && (isPLeftPresent || isPRightPresent)) {
            res = root;
            return;
        } else if((isPLeftPresent && isQRightPresent) || (isQLeftPresent && isPRightPresent)) {
            res = root;
            return;
        } 
        else {
            solve(root.left, p, q);
            solve(root.right, p, q);
        }
    }
    private Boolean isPPresent(TreeNode root, TreeNode target) {
        if(root == null) return false;
        if(!pmap.containsKey(root)) {
            pmap.put(root, root.val==target.val || isPPresent(root.left, target) || isPPresent(root.right, target));
        }
        return pmap.get(root);
    }
    private Boolean isQPresent(TreeNode root, TreeNode target) {
        if(root == null) return false;
        if(!qmap.containsKey(root)) {
            qmap.put(root, root.val==target.val || isQPresent(root.left, target) || isQPresent(root.right, target));
        }
        return qmap.get(root);
    }
}