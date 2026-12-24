class Solution {
    public boolean checkValid(int[][] mat) {
        for(int[] i : mat){
            Set<Integer> set = new HashSet<>();
            for(int j : i){
                set.add(j);
            }
            if(set.size()!=mat.length) return false;
        }
        for(int i=0; i<mat[0].length; i++){
            Set<Integer> set = new HashSet<>();
            for(int j=0; j<mat.length; j++){
                set.add(mat[j][i]);
            }
            if(set.size()!=mat.length) return false;
            
        }
         return true;
    }
}