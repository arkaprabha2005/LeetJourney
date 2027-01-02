class Solution {
    public int secondHighest(String s) {
        int[] num=new int[10];
        int x=2;
        for(char a:s.toCharArray()){
            if(a>=48 && a<=57) num[a-'0']++;
        }
        for(int i=num.length-1;i>=0;i--){
            if(num[i]>0 && x>0){
                x--;
            }
            if(num[i]>0 && x==0){
                return i;
            }

        }
        return -1;
    }
}