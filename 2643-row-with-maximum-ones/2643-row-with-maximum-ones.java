class Solution {
    public int[] rowAndMaximumOnes(int[][] nums) {
        int row = 0, maxC=0;
        for(int i=0; i<nums.length; i++){
            int count =0;
            for(int j=0; j<nums[0].length; j++){
                if(nums[i][j]==1) count++;
            }
            if(count>maxC){ row=i; maxC=count;}
        }
       return new int[]{row, maxC};
    }
}