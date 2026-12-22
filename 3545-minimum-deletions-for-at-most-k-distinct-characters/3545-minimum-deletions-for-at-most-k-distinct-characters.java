class Solution {
    public int minDeletion(String s, int k) {
        int del=0;
        int[] arr=new int[26];
        for(char a:s.toCharArray()){
            arr[a-'a']++;
        }
        int distinct=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0) distinct++;
        }
        Arrays.sort(arr);
        int start=0;
        while(distinct>k){
            if(arr[start]!=0){
            del+=arr[start++];
            distinct--;
            }
            else start++;
        }
        return del;

    }
}