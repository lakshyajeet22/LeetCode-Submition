class Solution {
    public boolean isHappy(int n) {
        List<Integer> list = new ArrayList<>();
        while(n>1){
            int sum =0;
            while(n>0){
                sum+=Math.pow(n%10, 2);
                n/=10;
            }
            if(list.contains(sum)) return false;
            list.add(sum);
            n=sum;
        }
        return true;
    }
}