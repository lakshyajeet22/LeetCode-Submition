class Solution {
    boolean solve(int[][] arr, int i, int j){
        for(int k=0; k<arr.length; k++){
            if( k!=i && arr[k][j]!=0) return false;
        }
        for(int k=0; k<arr[i].length; k++){
            if(k!=j && arr[i][k]!=0) return false;
        }
        return true;
    }
    public int numSpecial(int[][] mat) {
        int c=0;
        for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++){
                if(mat[i][j]==1 && solve(mat, i, j)) c++;
            }
        }
        return c;
    }
}