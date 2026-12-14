class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        int[] pref = new int[n + 1];
        Arrays.fill(pref, m);
        pref[0] = -1;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i + 1] = j;
                j++;
            }
        }
        int[] suff = new int[n + 1];
        Arrays.fill(suff, -1);
        suff[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            }
        }
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < n; i++) {
            int left = pref[i];
            int right = suff[i + 1];
            if (left + 1 < right) {
                sb.setCharAt(i, t.charAt(left + 1));
                break;
            }
        }
        String s1 = sb.toString();
        return isSubsequence(s1, t);
    }

    public boolean isSubsequence(String s, String t) {
        if (s.isEmpty()) {
            return true;
        }
        int sIndex = 0;
        int tIndex = 0;
        while (sIndex < s.length() && tIndex < t.length()) {
            if (s.charAt(sIndex) == t.charAt(tIndex)) {
                sIndex++;
            }
            tIndex++;
        }
        return sIndex == s.length();
    }
}
