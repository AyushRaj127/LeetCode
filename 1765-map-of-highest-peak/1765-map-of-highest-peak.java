class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;

        Queue<int[]> q = new ArrayDeque<>();
        int[][] height = new int[m][n];

        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (isWater[i][j] == 1) {
                    q.offer(new int[]{i, j});
                    height[i][j] = 0;
                } else {
                    height[i][j] = -1;
                }
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int row = curr[0];
            int col = curr[1];

            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if (newRow >= 0 && newCol >= 0 && newRow < m && newCol < n && height[newRow][newCol] == -1) {
                    height[newRow][newCol] = height[row][col] + 1;
                    q.offer(new int[]{newRow, newCol});
                }
            }
        }

        return height;
    }
}