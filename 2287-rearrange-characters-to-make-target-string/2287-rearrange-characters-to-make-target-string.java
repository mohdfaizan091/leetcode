class Solution {
    public int rearrangeCharacters(String s, String target) {
        int[] freq = new int[26];
        int[] targetFreq = new int[26]; 
        
        Stack<Character> st = new Stack<>();
        for (char ch : target.toCharArray()) {
            st.push(ch);
            targetFreq[ch - 'a']++; 
        }

        for (char ch : s.toCharArray()) {
            if (st.contains(ch)) {
                freq[ch - 'a']++;
            }
        }

        int minCopies = Integer.MAX_VALUE;
        for (char ch : target.toCharArray()) {
            int available = freq[ch - 'a'];
            int needed = targetFreq[ch - 'a'];
            minCopies = Math.min(minCopies, available / needed);
        }

        return minCopies;
    }
}
