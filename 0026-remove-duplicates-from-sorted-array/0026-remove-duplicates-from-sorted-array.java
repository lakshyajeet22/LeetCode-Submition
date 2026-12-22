class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> set = new TreeSet<>();
        for(int i : nums){
            set.add(i);
        }
        int i=0;
        for(int n : set){
            nums[i++]=n;
        }
        return i;
    }
}