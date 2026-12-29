class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int i = 0;
        int j = 0;
        int ans = -1;
        int vowel = 0;

        while(j < k) {
            char ch = s.charAt(j);
            if(isVowel(ch)) vowel++;
            j++;
        }

        ans = Math.max(ans , vowel);

        while(j < n) {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);

            if(isVowel(ch1)) {
                vowel--;
            }

            if(isVowel(ch2)) {
                vowel++;
            }

            ans = Math.max(ans , vowel);

            i++;
            j++;
        }

        return ans;
    }

    public boolean isVowel(char ch) {
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') return true;
        return false;
    }
}