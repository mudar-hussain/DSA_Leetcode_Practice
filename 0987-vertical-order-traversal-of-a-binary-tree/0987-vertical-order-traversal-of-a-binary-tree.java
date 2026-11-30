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
    Map<Integer, Map<Integer, List<Integer>>> map;
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        map = new HashMap<>();
        dfs(root, 0, 0);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> columnKeys = map.keySet().stream().sorted().toList();

        for(int i: columnKeys) {
            List<Integer> temp = new ArrayList<>();
            List<Integer> rowKeys = map.get(i).keySet().stream().sorted().toList();
            for(int j: rowKeys) {
                List<Integer> values = map.get(i).get(j);
                Collections.sort(values);
                temp.addAll(values);
            }
            res.add(temp);
        }
        return res;
    }
    private void dfs(TreeNode node, int row, int col) {
        if(node == null) return;
        // if(map.containsKey(col) && map.get(col).containsKey(row)) {
        //     map.get(col).get(row).add(node.val);
        // } else if (map.containsKey(col)) {
        //     List<Integer> temp = new ArrayList<>();
        //     temp.add(node.val);
        //     map.get(col).put(row, temp);
        // } else {
        //     List<Integer> temp = new ArrayList<>();
        //     temp.add(node.val);
        //     Map<Integer, List<Integer>> tempMap = new HashMap<>();
        //     tempMap.put(row, temp);
        //     map.put(col, tempMap);
        // }
        map.computeIfAbsent(col, k->new HashMap<>())
            .computeIfAbsent(row, k->new ArrayList<>())
            .add(node.val);
        dfs(node.left, row+1, col-1);
        dfs(node.right, row+1, col+1);
    }
}