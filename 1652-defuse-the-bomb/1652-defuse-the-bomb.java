class Solution {
    public int[] decrypt(int[] code, int k) {
        int n=code.length, i=0, j=0;
        int[] ans = new int[code.length];
        if(k==0){
            Arrays.fill(code, 0);
            return code;
        }else if(k<0){
            i=n+k;
            j=n-1;
        }else{
           i=1;
           j=k; 
        }
        int sum =0;
        for(int m=i; m<=j; m++){
            sum+=code[m];
        }
        for(int m=0; m<code.length; m++){
            ans[m]=sum;
            j++;
            sum+=code[j%n];
            sum-=code[i%n];
            i++;
        }
        return ans;
    }
}