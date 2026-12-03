class Solution {
    public int maximumWealth(int[][] arr) {
        int maxS=0;
        for(int i[] : arr){
            int sum=0;
            for(int j : i){
                sum+=j;
            }   
            maxS=Math.max(maxS, sum);     
        }
        return maxS;
    }
}