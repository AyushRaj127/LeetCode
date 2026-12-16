class Solution {
    private void markBoundary(int i, int j, int[][] grid, boolean[][] vis) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] != 1 || vis[i][j]) {
            return;
        }

        vis[i][j] = true;

        markBoundary(i - 1, j, grid, vis);
        markBoundary(i + 1, j, grid, vis);
        markBoundary(i, j - 1, grid, vis);
        markBoundary(i, j + 1, grid, vis);
    }

    public int numEnclaves(int[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int row = grid.length;
        int col = grid[0].length;
        int count = 0;
        boolean[][] vis = new boolean[row][col];

        for (int j = 0; j < col; j++) {
            markBoundary(0, j, grid, vis);
            markBoundary(row - 1, j, grid, vis);
        }

        for (int i = 0; i < row; i++) {
            markBoundary(i, 0, grid, vis);
            markBoundary(i, col - 1, grid, vis);
        }

        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    count++;
                }
            }
        }

        return count;
    }
}