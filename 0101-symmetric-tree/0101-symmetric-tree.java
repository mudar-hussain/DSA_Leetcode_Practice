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
    Stack<Integer> st;
    public boolean isSymmetric(TreeNode root) {
        st = new Stack<>();
        fillStack(root.left);
        return validateStack(root.right);
    }
    private void fillStack(TreeNode root) {
        if(root == null) {
            st.push(-101);
            return;
        }
        fillStack(root.left);
        fillStack(root.right);
        st.push(root.val);
    }
    private boolean validateStack(TreeNode root) {
        if(root == null) {
            if(st.pop() == -101) return true;
            else return false;
        }
        return root.val == st.pop() && validateStack(root.left) && validateStack(root.right);
    }
}