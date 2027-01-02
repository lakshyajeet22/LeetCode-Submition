class Solution {
    public String reversePrefix(String word, char chs) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<word.length(); i++){
            char ch = word.charAt(i);
            if(ch==chs){
                sb.append(word.substring(0, i+1));
                sb.reverse();
                sb.append(word.substring(i+1));
                return sb.toString();
            }
        }

        return word;
    }
}