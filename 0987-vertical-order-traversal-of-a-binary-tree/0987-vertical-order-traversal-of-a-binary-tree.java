 class Pair{
    TreeNode root;
    int row; 
    int col;
    Pair(TreeNode root, int row, int col){
        this.root=root;
        this.row=row;
        this.col=col;
    }
 }
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer, TreeMap<Integer, List<Integer>>> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0, 0));
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i<size; i++){
                Pair temp = q.poll();
                int row = temp.row;
                int col = temp.col;
                map.putIfAbsent(col, new TreeMap<>());
                map.get(col).putIfAbsent(row, new ArrayList<>());
                map.get(col).get(row).add(temp.root.val);
                if(temp.root.left!=null)
                    q.offer(new Pair(temp.root.left, row+1, col-1));
                if(temp.root.right!=null)
                     q.offer(new Pair(temp.root.right, row+1, col+1));
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(int i : map.keySet()){
        List<Integer> temp = new ArrayList<>();
            for(int j : map.get(i).keySet()){
                Collections.sort(map.get(i).get(j));
                temp.addAll(map.get(i).get(j));
            }
            ans.add(temp);
        }
        return ans;

    }
}