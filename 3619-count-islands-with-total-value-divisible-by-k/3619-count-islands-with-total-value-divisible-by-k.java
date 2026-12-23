class Solution {
    int count = 0;
    long sum = 0;

    private void dfs(int i, int j, int[][] grid, boolean[][] vis) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0 || vis[i][j]) {
            return;
        }

        sum += grid[i][j];
        vis[i][j] = true;

        dfs(i + 1, j, grid, vis);
        dfs(i - 1, j, grid, vis);
        dfs(i, j + 1, grid, vis);
        dfs(i, j - 1, grid, vis);
    }

    public int countIslands(int[][] grid, int k) {
        int row = grid.length;
        int col = grid[0].length;
        boolean[][] vis = new boolean[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] != 0 && !vis[i][j]) {
                    sum = 0;
                    dfs(i, j, grid, vis);
                    
                    if (sum % k == 0) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}