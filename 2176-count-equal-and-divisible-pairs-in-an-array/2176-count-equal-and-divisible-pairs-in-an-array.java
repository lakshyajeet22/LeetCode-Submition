class Solution {
    public int countPairs(int[] arr, int k) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        int count=0;
        for(int i=0; i<arr.length; i++){
            map.putIfAbsent(arr[i], new ArrayList<>());
            map.get(arr[i]).add(i);
            for(int j : map.get(arr[i])){
                if(i!=j && (i*j)%k==0) count++;
            }
        }
        return count;
    }
}