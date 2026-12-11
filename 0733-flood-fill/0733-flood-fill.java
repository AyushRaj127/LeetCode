class Solution {
    private void dfs(int i, int j, int num, int color, boolean[][] vis, int[][] image) {
        if (i < 0 || j < 0 || i >= image.length || j >= image[0].length || image[i][j] != num || vis[i][j]) {
            return;
        }

        vis[i][j] = true;
        image[i][j] = color;

        dfs(i - 1, j, num, color, vis, image);
        dfs(i + 1, j, num, color, vis, image);
        dfs(i, j - 1, num, color, vis, image);
        dfs(i, j + 1, num, color, vis, image);
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int num = image[sr][sc];
        boolean[][] vis = new boolean[image.length][image[0].length];

        if (num == color) {
            return image;
        }

        dfs(sr, sc, num, color, vis, image);

        return image;
    }
}