class Solution {
    private void dfs(int i, int j, boolean[][] vis, char[][] grid) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
            return;
        }

        if (grid[i][j] == '0' || vis[i][j]) {
            return;
        }

        vis[i][j] = true;

        dfs(i - 1, j, vis, grid);
        dfs(i + 1, j, vis, grid);
        dfs(i, j - 1, vis, grid);
        dfs(i, j + 1, vis, grid);
    }

    public int numIslands(char[][] grid) {
        int count = 0;
        boolean[][] vis = new boolean[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    count++;
                    dfs(i, j, vis, grid);
                }
            }
        }

        return count;
    }
}
