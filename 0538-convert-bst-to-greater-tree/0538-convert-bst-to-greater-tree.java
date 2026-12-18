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
    public TreeNode convertBST(TreeNode root) {
        convertBST(root, 0);
        return root;
    }
    
    public int convertBST(TreeNode root, int sum) {
        if(root == null) return 0;
        if(root.left == null && root.right == null) {
            root.val += sum;
            return root.val;
        }
        if(root.right != null) {
            root.val += convertBST(root.right, sum);
        } else {
            root.val += sum;
        }
        if(root.left != null) {
            return convertBST(root.left, root.val);
        }
        return root.val;
    }
}