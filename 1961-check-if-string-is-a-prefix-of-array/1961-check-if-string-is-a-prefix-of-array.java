class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";
        int n = words.length;

        for(int i=0 ; i<n ; i++) {
            str += words[i];
            if(s.equals(str)) return true;
        }
        
        return false;
    }
}