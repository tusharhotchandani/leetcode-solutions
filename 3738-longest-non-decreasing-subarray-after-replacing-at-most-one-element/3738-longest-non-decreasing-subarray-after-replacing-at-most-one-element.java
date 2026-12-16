class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 1;
        suffix[n-1] = 1;

        //prefix
        for(int i=1; i<n; i++){
            if(nums[i-1] <= nums[i]){
                prefix[i] = prefix[i-1]+1 ;
            }
            else{
                prefix[i] = 1;
            }
        }

        //suffix
        for(int i=n-2; i>=0; i--){
            if(nums[i+1] >= nums[i]){
                suffix[i] = suffix[i+1]+1;
            }
            else{
                suffix[i] = 1;
            }
        }

        //step 3 : max without replacement
        int ans=1;
        for(int i=0; i<n; i++){
            ans = Math.max(ans, prefix[i]);
        }

        //step 4 : with replacement
        for(int i=0; i<n; i++){

            int left = (i>0) ? prefix[i-1] :0;
            int right = (i<n-1) ? suffix[i+1] :0;

            if(i>0 && i<n-1 && nums[i-1]>nums[i+1]){
                ans = Math.max(ans,Math.max(left+1,right+1));
            }
            else{
                ans = Math.max(ans,left+right+1);
            }
        }
        return ans;
    }
}