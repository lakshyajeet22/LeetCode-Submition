class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        int count = 0, minL = Integer.MAX_VALUE;
        int l=0, r=0, idx=-1;
        while(r<s.length()){
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0)-1);
            if(map.get(s.charAt(r))>=0) count++;
            while(count==t.length()){
                if(r-l+1<minL){
                    minL=r-l+1;
                    idx=l;
                }
                map.put(s.charAt(l), map.get(s.charAt(l))+1);
                if(map.get(s.charAt(l))>0) count--;
                l++;
            }
            r++;
        }
    
        return idx==-1? "" :  s.substring(idx, minL+idx);

    }
}