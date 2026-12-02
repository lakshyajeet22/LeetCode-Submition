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
    void solve(Map<Integer, List<Integer>> map, int lvl, TreeNode root){
        if(root==null) return;
        map.putIfAbsent(lvl, new ArrayList<>());
        map.get(lvl).add(root.val);
        solve(map, lvl+1, root.left);
        solve(map, lvl+1, root.right);
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        TreeMap<Integer, List<Integer>> map= new TreeMap<>();
        solve(map, 0, root);
        List<List<Integer>> ans = new ArrayList<>();
        for(int i : map.keySet()){
            ans.add(map.get(i));
        }
        return ans;
    }
}