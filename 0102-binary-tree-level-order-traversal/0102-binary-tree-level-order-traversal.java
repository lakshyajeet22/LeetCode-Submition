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
    void solve( TreeMap<Integer, List<Integer>> map, int l, TreeNode root){
        if(root==null) return;
        map.putIfAbsent(l, new ArrayList<>());
        map.get(l).add(root.val);
        solve(map, l+1, root.left);
        solve(map, l+1, root.right);
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        TreeMap<Integer, List<Integer>> map = new TreeMap<>();
        solve(map, 0, root);
        for(int i : map.keySet()){
            ans.add(map.get(i));
        }
        return ans;
     }
}