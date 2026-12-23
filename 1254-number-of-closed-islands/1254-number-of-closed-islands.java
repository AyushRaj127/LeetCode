class Solution {
    int[][] directions = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

    private void dfs(int i, int j, int[][] grid, boolean[][] vis) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 1 || vis[i][j]) {
            return;
        }

        vis[i][j] = true;

        for (int[] dir : directions) {
            int newRow = i + dir[0];
            int newCol = j + dir[1];

            dfs(newRow, newCol, grid, vis);
        }
    }

    public int closedIsland(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        boolean[][] vis = new boolean[row][col];
        int count = 0;

        for (int i = 0; i < row; i++) {
            dfs(i, 0, grid, vis);
            dfs(i, col - 1, grid, vis);
        }

        for (int j = 0; j < col; j++) {
            dfs(0, j, grid, vis);
            dfs(row - 1, j, grid, vis);
        }

        for (int i = 1; i < row - 1; i++) {
            for (int j = 1; j < col - 1; j++) {
                if (grid[i][j] == 0 && !vis[i][j]) {
                    dfs(i, j, grid, vis);
                    count++;
                }
            }
        }

        return count;
    }
}