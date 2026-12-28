package graphs;

public class SurroundedRegions {

    int[][] dirs = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

    // Boundary DFS
    public void solve(char[][] board) {

        int rows = board.length;
        int cols = board[0].length;

        for (int row = 0; row < rows; row++) {
            dfs(board, row, 0);
            dfs(board, row, cols - 1);
        }

        for (int col = 0; col < cols; col++) {
            dfs(board, 0, col);
            dfs(board, rows - 1, col);
        }

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (board[row][col] == 'O')
                    board[row][col] = 'X'; // THese are the remaining 0's which can be captured and didnt turn into T.
                else if (board[row][col] == 'T')
                    board[row][col] = 'O';
            }
        }

    }

      

    public void dfs(char[][] board, int r, int c) {
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length)
            return;
        if (board[r][c] != 'O')
            return; // X, or already marked T
        board[r][c] = 'T';

        for (int[] dir : dirs) {
            int nr = r + dir[0];
            int nc = c + dir[1];

            dfs(board, nr, nc);
        }

    }
}
