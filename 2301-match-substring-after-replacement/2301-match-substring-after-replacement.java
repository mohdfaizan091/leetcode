class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        int n = mappings.length;
        for (int i = 0; i < n; i++) {
            char ch1 = mappings[i][0];
            char ch2 = mappings[i][1];
            map.putIfAbsent(ch2, new HashSet<>());
            map.get(ch2).add(ch1);
        }

        int sLen = s.length();
        int subLen = sub.length();
        int i = 0;

        while (i <= sLen - subLen) {
            char firstSub = sub.charAt(0);
            char firstS = s.charAt(i);

            boolean firstMatches = (firstS == firstSub) || (map.containsKey(firstS) && map.get(firstS).contains(firstSub));

            if (!firstMatches) {
                i++;
            } else {
                int k = i;
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < subLen; j++) {
                    if (sub.charAt(j) == s.charAt(k)) {
                        sb.append(sub.charAt(j));
                        k++;
                    } else if (map.containsKey(s.charAt(k)) && map.get(s.charAt(k)).contains(sub.charAt(j))) {
                        sb.append(sub.charAt(j));
                        k++;
                    } else {
                        break;
                    }
                }
                
                if (sb.toString().equals(sub)) {
                    return true;
                }
                
                i++; 
            }
        }
        return false;
    }
}
