class Solution {
    public String resultingString(String s) {

        StringBuilder sb=new StringBuilder();

        for(char ch:s.toCharArray()){
            if(sb.length()==0){
                sb.append(ch);

            }
            else{
                if(Math.abs(ch-sb.charAt(sb.length()-1))==1 || (ch=='a' && sb.charAt(sb.length()-1)=='z')||(ch=='z' && sb.charAt(sb.length()-1)=='a')){
                    sb.deleteCharAt(sb.length()-1);
                }
                else{
                    sb.append(ch);
                }
            }
        }
        return sb.toString();
    }
}