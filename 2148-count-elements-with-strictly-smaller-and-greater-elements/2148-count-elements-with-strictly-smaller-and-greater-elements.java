class Solution {
    public int countElements(int[] nums) {
        int count = 0;
        for(int i=0; i<nums.length; i++){
            boolean sm = false, gr=false;
            for(int j=0; j<nums.length; j++){
                if( nums[i]<nums[j] ) sm=true;
                if(nums[i]>nums[j])
                gr=true;
            }
            if(sm && gr) count++;
        }
        return count;
    }
}