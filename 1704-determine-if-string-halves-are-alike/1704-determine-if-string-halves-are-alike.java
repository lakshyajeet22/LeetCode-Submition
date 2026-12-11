class Solution {
    boolean isVowel(char ch){
        if(ch=='a' || ch=='e'||ch=='i' || ch=='o'||ch=='u' || ch=='A'||ch=='E' || ch=='I'||ch=='O' || ch=='U'){
            return true;
        }
        return false;
    }
    public boolean halvesAreAlike(String s) {
        int i=0, j=s.length()-1, lC=0, rC=0;
        while(i<j){
            if(isVowel(s.charAt(i++))) lC++;
            if(isVowel(s.charAt(j--))) rC++;
        }
        return lC==rC;
    }
}