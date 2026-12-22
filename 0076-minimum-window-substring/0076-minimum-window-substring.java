class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        int i=0, stIdx=-1, minL = Integer.MAX_VALUE, count = 0;
        for(int j=0; j<s.length(); j++){
            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0)-1);
            if(map.get(ch)>=0) count++;
            while(count==t.length()){
                char c = s.charAt(i);
                if(minL>j-i+1){
                    minL=j-i+1;
                    stIdx=i;
                }
                map.put(c, map.get(c)+1);
                if(map.get(c)>0) count--;
                i++;
            }
            
        }
        if(stIdx ==-1 ) return "";
        return s.substring(stIdx, stIdx + minL);
    }
}