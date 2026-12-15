class Solution {
    public String makeGood(String s) {
        if (s.length() == 0) return "";
        
        Stack<Character> st = new Stack<>();
        int n = s.length();
        
        for (int i = n - 1; i > 0; i--) {
            st.push(s.charAt(i));
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        
        while (!st.isEmpty()) {
            if (sb.length() == 0) {
                sb.append(st.pop());
            } else {
                char last = sb.charAt(sb.length() - 1);
                char curr = st.peek();
                
                if (Character.isUpperCase(last) && Character.isLowerCase(curr) 
                    && Character.toLowerCase(last) == Character.toLowerCase(curr)) {
                    sb.deleteCharAt(sb.length() - 1);
                    st.pop();
                } 
                else if (Character.isLowerCase(last) && Character.isUpperCase(curr) 
                         && Character.toLowerCase(last) == Character.toLowerCase(curr)) {
                    sb.deleteCharAt(sb.length() - 1);
                    st.pop();
                } 
                else {
                    sb.append(st.pop());
                }
            }
        }
        
        return sb.toString();
    }
}
