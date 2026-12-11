class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        int[] copy = score.clone();
        
        HashMap<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            indexMap.put(score[i], i);
        }
        
        Arrays.sort(score);
        
        HashMap<Integer, String> rankMap = new HashMap<>();
        for (int i = n - 1; i >= 0; i--) {
            int rank = n - i;
            
            if (rank == 1) {
                rankMap.put(score[i], "Gold Medal");
            } else if (rank == 2) {
                rankMap.put(score[i], "Silver Medal");
            } else if (rank == 3) {
                rankMap.put(score[i], "Bronze Medal");
            } else {
                rankMap.put(score[i], String.valueOf(rank));
            }
        }
        
        String[] ans = new String[n];
        for (int i = 0; i < n; i++) {
            int originalIdx = indexMap.get(copy[i]);
            ans[originalIdx] = rankMap.get(copy[i]);
        }
        
        return ans;
    }
}
