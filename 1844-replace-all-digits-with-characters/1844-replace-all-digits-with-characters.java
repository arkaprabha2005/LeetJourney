class Solution {
    public String replaceDigits(String s) {
        char[] ans=new char[s.length()];
        int index=0;
        char[] arr=s.toCharArray();
        for(int i=0;i<s.length();i++){
            if(i%2==0) ans[index++]=arr[i];
            else {
                ans[index++]=(char)(arr[i-1]+Integer.parseInt(String.valueOf(arr[i])));
            }
        }
        return new String(ans);
    }
}