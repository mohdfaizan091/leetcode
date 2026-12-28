class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int size = triangle.size();
        int[][] memo = new int[size][size];
        for (int[] row : memo) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        return minimum(triangle, memo, 0, 0);
    }

    private int minimum(List<List<Integer>> triangle, int[][] memo, int r, int c) {
        if (r == triangle.size() - 1) {
            return triangle.get(r).get(c);
        }

        if (memo[r][c] != Integer.MAX_VALUE) {
            return memo[r][c];
        }

        int down = minimum(triangle, memo, r + 1, c);
        int diagonal = minimum(triangle, memo, r + 1, c + 1);

        memo[r][c] = triangle.get(r).get(c) + Math.min(down, diagonal);
        return memo[r][c];
    }
}
