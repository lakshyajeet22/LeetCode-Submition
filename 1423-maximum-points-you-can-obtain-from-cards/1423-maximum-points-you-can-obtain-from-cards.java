class Solution {
    public int maxScore(int[] arr, int k) {
        int sum =0, mx=0;
        for(int i=0; i<k; i++){
            sum+=arr[i];
        }
        mx=sum;
        int j = k-1;
        int i=arr.length-1;
        while(k>0){
            sum+=arr[i--];
            sum-=arr[j--];
            mx=Math.max(sum, mx);
            k--;
        }
        return mx;
    }
}