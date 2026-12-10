class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> h1=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            h1.put(nums[i],i);
        }
        for(int[] i:operations){
            int x=h1.get(i[0]);
            h1.remove(i[0]);
            nums[x]=i[1];
            h1.put(i[1],x);
        }
        // Integer[] keys=h1.keySet().toArray(new Integer[0]);
        // for(int i=0;i<nums.length;i++){
        //     nums[h1.get(keys[i])]=keys[i];
        // }
        return nums;
    }
}