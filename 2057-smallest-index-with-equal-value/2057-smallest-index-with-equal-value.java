class Solution {
    public int smallestEqual(int[] nums) {
        int j=0;
        for(int i : nums){
            if(i==j++%10) return j-1;
        }
        return -1;
    }
}