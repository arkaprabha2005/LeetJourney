class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l1=new ArrayList<>();
        HashMap<Integer,Integer> h1=new HashMap<>();
        for(Integer i:bulbs){
            h1.put(i,(h1.getOrDefault(i,0)+1)%2);
        }
        for(Integer i:h1.keySet()){
            if(h1.get(i)%2==1) l1.add(i);
        }
        Collections.sort(l1);
        return l1;
    }
}