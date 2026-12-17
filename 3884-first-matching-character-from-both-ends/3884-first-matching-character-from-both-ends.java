class Solution {
    public int firstMatchingIndex(String s) {
        int len = s.length();
        int l=0;
        int r=len-1;

        while(l<=r){
            if(s.charAt(l)==s.charAt(r)) return l;
            l++;
            r--;
        }
        return -1;

    }
}