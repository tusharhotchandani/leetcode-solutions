class Solution {

    public char shift(char c, int x){
        int t = c+ (x-'0');
        return (char)t;
    }

    public String replaceDigits(String s) {
        char[] ch = s.toCharArray();
        for(int i=1; i<ch.length; i=i+2){
            ch[i] = (char)shift(ch[i-1],ch[i]);
        }
        String ans = new String(ch);
        return ans;
    }
}