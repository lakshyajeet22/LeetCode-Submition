class Solution {
    public int numJewelsInStones(String jewels, String stones) {
    //    HashSet<Character> set = new HashSet<>();
       int c=0;
       for(char ch : stones.toCharArray()){
            if(jewels.indexOf(ch)!=-1) c++;
       }
        return c;
    }
}