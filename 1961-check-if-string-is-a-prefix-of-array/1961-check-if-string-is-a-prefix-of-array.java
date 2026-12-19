class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int start=0,end=0;
        for(int i=0;i<words.length;i++){
            end+=words[i].length();
            if(end<=s.length() && s.substring(start,end).equals(words[i])){
                start=end;
                if(start==s.length()) return true;
            }
            else return false;
        }
        return false;
    }
}