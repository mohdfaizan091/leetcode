class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        HashMap<List<Integer>, Integer> rowCounts = new HashMap<>();

        for (int[] row : grid) {
            List<Integer> rowList = new ArrayList<>(n);
            for (int val : row) {
                rowList.add(val);
            }
            rowCounts.put(rowList, rowCounts.getOrDefault(rowList, 0) + 1);
        }

        int pairs = 0;
        for (int col = 0; col < n; col++) {
            List<Integer> colList = new ArrayList<>(n);
            for (int row = 0; row < n; row++) {
                colList.add(grid[row][col]);
            }
            pairs += rowCounts.getOrDefault(colList, 0);
        }

        return pairs;
    }
}
