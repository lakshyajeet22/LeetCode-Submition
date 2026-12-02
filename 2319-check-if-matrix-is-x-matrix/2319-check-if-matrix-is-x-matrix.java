class Solution {
    public boolean checkXMatrix(int[][] nums) {
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums[0].length; j++){
                if(i!=j && i+j!=(nums[i].length-1) && nums[i][j]!=0) return false;
                if((i==j || i+j==(nums[i].length-1)) && nums[i][j]==0) return false;
            }
        }
        return true;
    }
}