class Solution {

    int endRow;
    int endCol;
    int m, n;

    public int[][] findFarmland(int[][] land) {

        m = land.length;
        n = land[0].length;

        boolean[][] isVisited = new boolean[m][n];

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !isVisited[i][j]) {

                    int startRow = i;
                    int startCol = j;

                    endRow = i;
                    endCol = j;

                    DFS(land, isVisited, i, j);

                    List<Integer> curr = new ArrayList<>();

                    curr.add(startRow);
                    curr.add(startCol);
                    curr.add(endRow);
                    curr.add(endCol);

                    ans.add(curr);
                }
            }
        }

        int[][] result = new int[ans.size()][4];

        for (int i = 0; i < ans.size(); i++) {
            for (int j = 0; j < 4; j++) {
                result[i][j] = ans.get(i).get(j);
            }
        }

        return result;
    }

    public void DFS(int[][] land, boolean[][] isVisited,
                    int row, int col) {

        if (row < 0 || col < 0 || row >= m || col >= n ||
            land[row][col] == 0 || isVisited[row][col]) {
            return;
        }

        isVisited[row][col] = true;

        endRow = Math.max(endRow, row);
        endCol = Math.max(endCol, col);

        // Down
        DFS(land, isVisited, row + 1, col);

        // Right
        DFS(land, isVisited, row, col + 1);

        // Up
        DFS(land, isVisited, row - 1, col);

        // Left
        DFS(land, isVisited, row, col - 1);
    }
}