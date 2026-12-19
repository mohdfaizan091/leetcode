class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        int n = words.length;
        List<String> ans = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            String word = words[i];

            if (word.length() != pattern.length()) {
                continue;
            }
            
            HashMap<Character, Character> map1 = new HashMap<>();
            HashMap<Character, Character> map2 = new HashMap<>();
            boolean isMatch = true;
            
            for (int j = 0; j < word.length(); j++) {
                char ch1 = word.charAt(j);
                char ch2 = pattern.charAt(j);
                
                if (!map1.containsKey(ch1) && !map2.containsKey(ch2)) {
                    map1.put(ch1, ch2);
                    map2.put(ch2, ch1);
                } else if (map1.containsKey(ch1)) {
                    if (map1.get(ch1) != ch2) {
                        isMatch = false;
                        break;
                    }
                } else if (map2.containsKey(ch2)) {
                    if (map2.get(ch2) != ch1) {
                        isMatch = false;
                        break;
                    }
                }
            }
            if (isMatch) {
                ans.add(word);
            }
        }
        return ans;
    }
}
