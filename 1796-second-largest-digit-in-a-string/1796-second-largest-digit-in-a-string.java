class Solution {
    public int secondHighest(String s) {

        int[] arr = new int[s.length()];
        int indx = 0;

        for(char c : s.toCharArray()) {

            int x = c - '0';

            if(x >= 0 && x <= 9) {
                arr[indx] = x;
                indx++;
            }
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for(int i = 0; i < indx; i++) {
            if(arr[i] > max1) {

                max2 = max1;
                max1 = arr[i];
            }
            else if(arr[i] < max1 && arr[i] > max2) {

                max2 = arr[i];
            }
        }

        if(max2 == Integer.MIN_VALUE) {
            return -1;
        }

        return max2;
    }
}