class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> h1=new HashMap<>();
        for(String a:arr){
            h1.put(a,h1.getOrDefault(a,0)+1);
        }
        int j=1;
        for(String a:arr){
            if(h1.get(a)==1 && j==k){
                return a;
            }
            else if(h1.get(a)==1) j++;
        }
        return "";
    }
}