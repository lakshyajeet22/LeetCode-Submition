class Solution {
    public boolean judgeCircle(String s) {
        int x=0, y=0;
        for(char ch : s.toCharArray()){
            if(ch=='U') y++;
            else if(ch=='D') y--;
            else if(ch=='L') x--;
            else x++;
        }
        return x==0 && y==0;
    }
}