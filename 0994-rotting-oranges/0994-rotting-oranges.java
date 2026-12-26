class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh = 0;
        int minute = 0;
        Queue<int[]> q = new ArrayDeque<>();

        int[][] directions = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new int[]{i, j});
                }

                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();

            for (int k = 0; k < size; k++) {
                int[] curr = q.poll();

                int i = curr[0];
                int j = curr[1];

                for (int[] dir : directions) {
                    int ni = i + dir[0];
                    int nj = j + dir[1];

                    if (ni >= 0 && nj >= 0 && ni < grid.length && nj < grid[0].length && grid[ni][nj] == 1) {
                        grid[ni][nj] = 2;
                        q.offer(new int[]{ni, nj});
                        fresh--;
                    }
                }
            }

            minute++;
        }

        return fresh > 0 ? -1 : minute;
    }
}