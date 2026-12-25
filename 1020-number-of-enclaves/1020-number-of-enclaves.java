class Solution {
    int ans;
    int row;
    int col;
    boolean touchesBoundary;

    public int numEnclaves(int[][] grid) {
        ans = 0;
        row = grid.length;
        col = grid[0].length;
        boolean[][] isvis = new boolean[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 1 && !isvis[i][j]) {
                    touchesBoundary = false;
                    int islandSize = countLand(grid, isvis, i, j);
                    
                    if (!touchesBoundary) {
                        ans += islandSize;
                    }
                }
            }
        }
        return ans;
    }

    public int countLand(int[][] grid, boolean[][] isvis, int r, int c) {
        if (r < 0 || r >= row || c < 0 || c >= col || grid[r][c] == 0 || isvis[r][c]) {
            return 0;
        }

        if (r == 0 || r == row - 1 || c == 0 || c == col - 1) {
            touchesBoundary = true;
        }

        isvis[r][c] = true;

        return 1 + countLand(grid, isvis, r + 1, c)
                 + countLand(grid, isvis, r - 1, c)
                 + countLand(grid, isvis, r, c + 1)
                 + countLand(grid, isvis, r, c - 1);
    }
}
