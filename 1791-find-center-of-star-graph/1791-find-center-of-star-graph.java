class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> h1=new HashMap<>();
        int[] op=new int[edges.length+2];
        for(int[] a:edges){
            op[a[0]]++;
            op[a[1]]++;
        }
        int max=0;
        int p=0;
        for(int i=0;i<op.length;i++){
            if(op[i]>max){
                max=op[i];
                p=i;
            }
        }
        return p;

    }
}