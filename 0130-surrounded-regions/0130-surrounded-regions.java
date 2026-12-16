class Solution {
    private void markBoundary(int i, int j, char[][] board, boolean[][] vis) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] == 'X' || vis[i][j]) {
            return;
        }

        vis[i][j] = true;

        markBoundary(i + 1, j, board, vis);
        markBoundary(i - 1, j, board, vis);
        markBoundary(i, j + 1, board, vis);
        markBoundary(i, j - 1, board, vis);
    }

    private void dfs(int i, int j, char[][] board, boolean[][] vis) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] == 'X' || vis[i][j]) {
            return;
        }

        vis[i][j] = true;
        board[i][j] = 'X';

        dfs(i + 1, j, board, vis);
        dfs(i - 1, j, board, vis);
        dfs(i, j + 1, board, vis);
        dfs(i, j - 1, board, vis);
    }
    
    public void solve(char[][] board) {
        if (board.length == 0 || board[0].length == 0) return;

        int row = board.length;
        int col = board[0].length;

        boolean[][] vis = new boolean[row][col];
    
        for (int j = 0; j < col; j++) {
            if (board[0][j] == 'O' && !vis[0][j]) {
                markBoundary(0, j, board, vis);
            }
        }

        for (int i = 0; i < row; i++) {
            if (board[i][0] == 'O' && !vis[i][0]) {
                markBoundary(i, 0, board, vis);
            }
        }

        for (int j = 0; j < col; j++) {
            if (board[row - 1][j] == 'O' && !vis[row - 1][j]) {
                markBoundary(row - 1, j, board, vis);
            }
        }

        for (int i = 0; i < row; i++) {
            if (board[i][col - 1] == 'O' && !vis[i][col - 1]) {
                markBoundary(i, col - 1, board, vis);
            }
        }

        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col; j++) {
                if (board[i][j] == 'O' && !vis[i][j]) {
                    dfs(i, j, board, vis);
                }
            }
        }
    }
}