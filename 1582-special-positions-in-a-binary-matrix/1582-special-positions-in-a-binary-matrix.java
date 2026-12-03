class Solution {
    boolean isValid(int[][] arr, int i, int j){
        for(int k=0; k<arr[i].length; k++){
            if(arr[i][k]!=0 && j!=k) return false;
        }
        for(int k=0; k<arr.length; k++){
            if(arr[k][j]!=0 && i!=k) return false;
        }
        return true;
    }
    public int numSpecial(int[][] arr) {
        int count =0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(arr[i][j]==1 && isValid(arr, i, j)) count ++;
            }
        }
        return count;
    }

}