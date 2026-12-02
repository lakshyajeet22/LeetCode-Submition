class Solution {
    public int countNegatives(int[][] arr) {
        int c = 0;
        for(int i=0; i<arr.length; i++){
            int j=0, k=arr[i].length-1; 
            while(j<=k){
                int mid = j+(k-j)/2;
                if(arr[i][mid]<0) k=mid-1;
                else j=mid+1;
            }
            c+=arr[i].length-k-1;
        }
        return c;
    }
}