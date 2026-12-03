class Solution {
    public int[] rowAndMaximumOnes(int[][] arr) {
        int row=0, maxC=0;
        for(int i=0; i<arr.length; i++){
            int count =0;
            for(int j : arr[i]){
                if(j==1) count++;
            }
            if(count>maxC){
                maxC=count;
                row=i;
            }
        }
        return new int[]{row, maxC};
    }
}