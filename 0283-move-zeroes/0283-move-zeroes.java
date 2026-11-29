class Solution {
    void swap(int[] arr, int i, int j){
        int t = arr[i];
        arr[i]=arr[j];
        arr[j]=t;
    }
    public void moveZeroes(int[] nums) {
        int i=0, j=0;
        while(j<nums.length && i< nums.length){
            if(nums[i]!=0){ i++; j++;}
            else if(nums[j]==0) j++;
            else if(nums[j]!=0) swap(nums, i++, j++); 
        }
    }
}