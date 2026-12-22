class Solution {
    public int removeDuplicates(int[] arr) {
        TreeSet<Integer> set = new TreeSet<>();
        for(int i : arr){
            set.add(i);
        }
        int i = 0;
        for(int n : set){
            arr[i++]=n;
        }
        return set.size();
    }
}