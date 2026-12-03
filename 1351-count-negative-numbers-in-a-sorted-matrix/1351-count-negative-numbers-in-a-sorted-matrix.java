class Solution {
    public int countNegatives(int[][] arr) {
        int count =0;
        for(int[] i: arr){
            for(int j : i){
                if(j<0) count++;
            }
        }
        return count;
    }
}