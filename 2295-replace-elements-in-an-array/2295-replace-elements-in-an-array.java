class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer, Integer> ht = new HashMap<>();

        for(int i=0; i<nums.length ; i++){
            ht.put(nums[i] , i);
        }

        int x,y;
        for(int j=0 ; j<operations.length ; j++){
            x = operations[j][0];
            y = operations[j][1];

            if(ht.containsKey(x)){
                int indx = ht.get(x);
                nums[indx] = y;
                ht.remove(x);
                ht.put(y,indx);
            }
        }
        return nums;
    }
}