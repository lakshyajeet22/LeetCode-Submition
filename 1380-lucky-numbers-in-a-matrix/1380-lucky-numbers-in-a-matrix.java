class Solution {
    public List<Integer> luckyNumbers(int[][] arr) {
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<arr.length; i++){
            int min = arr[i][0];
            int col =0;
            for(int j=0; j<arr[0].length; j++){
                if(arr[i][j]<min){
                    min=arr[i][j];
                    col=j;
                }
            }
            boolean f = true;
            for(int k=0; k<arr.length; k++){
                if(arr[k][col]>min) {
                    f=false;
                    break;
                }
            }
            if(f) ans.add(min);
        }
        return ans;
    }
}