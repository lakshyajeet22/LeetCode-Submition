class Solution {
    public int countDigits(int n) {
        int copy=n;
        int c=0;
        while(copy>0){
            if(copy%10!=0 && n%(copy%10)==0) c++;
            copy/=10;
        }
        return c;
    }
}