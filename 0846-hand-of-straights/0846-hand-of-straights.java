class Solution {
    public boolean isNStraightHand(int[] hand, int k) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int i : hand){
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        while(!map.isEmpty()){
            int key = map.firstKey();
            for(int i=key; i<key+k; i++){
                if(!map.containsKey(i)) return false;
                map.put(i, map.get(i)-1);
                if(map.get(i)==0) map.remove(i);
            }
        }
        return true;
    }
}