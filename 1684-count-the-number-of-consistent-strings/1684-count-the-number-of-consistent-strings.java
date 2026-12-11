class Solution {
    public int countConsistentStrings(String s, String[] arr) {
        int count = 0;
        for(int i=0; i<arr.length; i++){
            String n = arr[i];
            boolean flag = true;
            for(int j=0; j<n.length(); j++){
                if(s.indexOf(n.charAt(j))==-1){
                    flag=false;
                 break;
                    
                }
            }
            if(flag) count++;
        }
        return count;

    }
}