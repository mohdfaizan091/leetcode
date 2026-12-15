import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int n = grid.length;
        int m = grid[0].length;

        k = k % (n * m);

        while (k > 0) {
            int[][] temp = new int[n][m];
            
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (j < m - 1) {
                        temp[i][j + 1] = grid[i][j];
                    }
                    if (j == m - 1 && i < n - 1) {
                        temp[i + 1][0] = grid[i][j];
                    }
                    if (i == n - 1 && j == m - 1) {
                        temp[0][0] = grid[i][j];
                    }
                }
            }
            grid = temp;
            k--;
        }
        
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                row.add(grid[i][j]);
            }
            result.add(row);
        }

        return result;
    }
}
