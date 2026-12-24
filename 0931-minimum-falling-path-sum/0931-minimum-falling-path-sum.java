class Solution {
    int row;
    int col;
    Integer[][] memo;

    public int minFallingPathSum(int[][] matrix) {
        int ans = Integer.MAX_VALUE;
        row = matrix.length;
        col = matrix[0].length;
        memo = new Integer[row][col];

        for (int i = 0; i < col; i++) {
            ans = Math.min(ans, minFallingSum(matrix, 0, i));
        }

        return ans;
    }

    public int minFallingSum(int[][] matrix, int r, int c) {
        if (r == row - 1) {
            return matrix[r][c];
        }

        if (memo[r][c] != null) {
            return memo[r][c];
        }

        int minNext = minFallingSum(matrix, r + 1, c);

        if (c > 0) {
            minNext = Math.min(minNext, minFallingSum(matrix, r + 1, c - 1));
        }

        if (c < col - 1) {
            minNext = Math.min(minNext, minFallingSum(matrix, r + 1, c + 1));
        }

        return memo[r][c] = matrix[r][c] + minNext;
    }
}
