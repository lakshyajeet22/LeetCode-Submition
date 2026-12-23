class Solution {
    public int mostFrequentEven(int[] nums) {
        int maxF =0, ans = -1;
        HashMap<Integer, Integer> map = new HashMap();
        for(int i : nums){
            if(i%2==0) map.put(i, map.getOrDefault(i, 0)+1);
        }
        for(int i : map.keySet()){
            if(map.get(i)>maxF){
                maxF=map.get(i);
                ans = i;
            }else if(map.get(i)==maxF && ans>i) ans = i;
        }
        return ans;
    }
}