class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefix=new long[nums.length];
        //int[] suffix=new int[nums.length];
        prefix[0]=nums[0];
        //suffix[nums.length-1]=nums[nums.length-1];
        long total=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=nums[i]+prefix[i-1];
            //suffix[nums.length-i-1]=suffix[nums.length-i]+nums[nums.length-i-1];
            total+=nums[i];
        }
         long min = Long.MAX_VALUE;
        int ans = 0;
        int n=nums.length;

        for(int i=0; i<n; i++) {
            long left = prefix[i]/(i+1);
            long right = (i == n-1) ? 0 : (total-prefix[i])/(n-i-1);

            long diff = Math.abs(left-right);

            if(diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}