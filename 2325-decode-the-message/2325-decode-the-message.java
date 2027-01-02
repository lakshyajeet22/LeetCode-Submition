class Solution {
    public String decodeMessage(String key, String m ) {
        Map<Character, Character> map = new HashMap<>();
        int  c = 97;
        for(char ch : key.toCharArray()){
            if(!map.containsKey(ch) && ch!=' '){
                map.put(ch, (char)c++);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : m.toCharArray()){
            if(ch!=' ') sb.append(map.get(ch));
            else sb.append(' ');
        }
        return sb.toString();
    }
}