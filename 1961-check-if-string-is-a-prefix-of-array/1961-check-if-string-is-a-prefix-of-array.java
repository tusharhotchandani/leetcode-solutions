class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String con = "";
        for(String a : words){
            con = con+a;
            if(s.equals(con)) return true;
        }
        return false;
    }
}