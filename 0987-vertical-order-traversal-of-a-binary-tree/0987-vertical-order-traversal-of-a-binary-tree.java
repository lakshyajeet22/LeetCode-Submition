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
 class Pair{
    int row, col;
    TreeNode root;
    Pair(TreeNode root, int col, int row){
        this.col=col; this.row=row; this.root=root;
    }
 }
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        TreeMap<Integer,TreeMap<Integer, List<Integer>>> map = new TreeMap<>();
        q.offer(new Pair(root, 0, 0));
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i<size; i++){
                Pair temp = q.poll();
                int col=temp.col, row = temp.row;
                map.putIfAbsent(col, new TreeMap<>());
                map.get(col).putIfAbsent(row, new ArrayList<>());
                map.get(col).get(row).add(temp.root.val);
                if(temp.root.left!=null){
                    q.offer(new Pair(temp.root.left, col-1, row+1));
                }
                if(temp.root.right!=null){
                    q.offer(new Pair(temp.root.right, col+1, row+1));
                }
            }
        }
        for(int i : map.keySet()){
            List<Integer> temp= new ArrayList<>();
            for(int j: map.get(i).keySet()){
                Collections.sort(map.get(i).get(j));
                temp.addAll(map.get(i).get(j));
            }
            ans.add(temp);
        }
        return ans;
    }
}