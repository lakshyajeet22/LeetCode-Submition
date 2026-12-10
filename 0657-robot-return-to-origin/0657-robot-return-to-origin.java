class Solution {
    public boolean judgeCircle(String s) {
        int i=0, j=0;
        for(char ch : s.toCharArray()){
            if(ch=='U') j++;
            else if(ch=='D') j--;
            else if(ch=='L') i--;
            else i++;
        }
        return i==0 && j==0;
    }
}