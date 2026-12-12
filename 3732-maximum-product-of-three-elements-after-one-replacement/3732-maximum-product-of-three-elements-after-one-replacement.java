class Solution {
    public long maxProduct(int[] nums) {
        long l=Math.abs(nums[0])>Math.abs(nums[1])?nums[0]:nums[1];
        long sl=Math.abs(nums[0])<Math.abs(nums[1])?nums[0]:nums[1];
        for(int i=2;i<nums.length;i++){
            if(Math.abs(nums[i])>=Math.abs(l)){
                sl=l;
                l=nums[i];
            }
            else if(Math.abs(nums[i])>Math.abs(sl) && Math.abs(nums[i])<=Math.abs(l)){
                sl=nums[i];
            }
        }
        return Math.abs(l)*Math.abs(sl)*Math.abs(100000);
    }
}