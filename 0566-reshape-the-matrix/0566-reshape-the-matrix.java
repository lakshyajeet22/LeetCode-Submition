class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int[][] ans = new int[r][c];
        int k=0, m=0;
        if(r*c != mat.length*mat[0].length) return mat;
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(m==mat[0].length){
                    k++;
                    m=0;
                }
                if(k==mat.length) return ans;
                ans[i][j]=mat[k][m++];
                
            }
        }
        return ans;
    }
}