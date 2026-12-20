class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        int range;
        
        int max = nums[0];
        int min = nums[0];
        int i=0;
        int j=1;

        while(i<j && i<n &&j<n){
            if(nums[j]>max) max = nums[j];
            if(nums[j]<min) min = nums[j];
            range = max-min;
            ans = ans+range;

            j++;

            if(j==n){
                i++;
                j=i+1;
                max = nums[i];
                min = nums[i];
            } 
        }
        return ans;
    }
}