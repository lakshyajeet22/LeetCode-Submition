class Solution {
    public String toLowerCase(String s) {
        String ans = "";
        for(char ch : s.toCharArray()){
            ans+=Character.toLowerCase(ch);
        }
        return ans;
    }
}