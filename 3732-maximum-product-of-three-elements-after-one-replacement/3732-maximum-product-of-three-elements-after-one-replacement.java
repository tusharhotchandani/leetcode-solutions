class Solution {
    public long maxProduct(int[] nums) {
        long ans =0;

        int max = Integer.MIN_VALUE;
        int max1 = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int min1 = Integer.MAX_VALUE;

        for(int i=0; i<nums.length; i++){
            if(nums[i] >= max){
                max1 = max;
                max = nums[i];
            }
            else if(nums[i] > max1) max1 = nums[i];
            //
            if(nums[i] <= min){
                min1 = min;
                min = nums[i];
            }
            else if(nums[i]<min1) min1 = nums[i];
            //
        }
        long ten = 100000;

        long a = (long)max*min*(-ten);
        long b = (long)min*min1*ten;
        long c = (long)max*max1*ten;
        
        ans = Math.max(a,Math.max(b,c));
        return ans;
    }
}