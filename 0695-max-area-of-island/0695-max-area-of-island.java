class Solution {
    private int dfs(int i, int j, int[][] grid, boolean[][] vis) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0 || vis[i][j]) {
            return 0;
        }

        vis[i][j] = true;

        return 1 + dfs(i + 1, j, grid, vis) + dfs(i - 1, j, grid, vis) + dfs(i, j + 1, grid, vis) + dfs(i, j - 1, grid, vis);
    }

    public int maxAreaOfIsland(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int max = 0;
        boolean[][] vis = new boolean[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    max = Math.max(max, dfs(i, j, grid, vis));
                }
            }
        }

        return max;
    }
}