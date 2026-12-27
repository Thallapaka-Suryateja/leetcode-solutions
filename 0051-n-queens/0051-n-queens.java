class Solution {
    public List<List<String>> solveNQueens(int n) {

        int[][] chess = new int[n][n];
        List<List<String>> ans = new ArrayList<>();

        solve(chess, 0, n, ans);

        return ans;
    }

    public void solve(int[][] chess, int row, int n, List<List<String>> ans) {

        // Base case
        if (row == n) {

            List<String> board = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                StringBuilder s = new StringBuilder();

                for (int j = 0; j < n; j++) {
                    if (chess[i][j] == 1) {
                        s.append("Q");
                    } else {
                        s.append(".");
                    }
                }

                board.add(s.toString());
            }

            ans.add(board);
            return;
        }

        // Try placing queen in every column
        for (int col = 0; col < n; col++) {

            if (isSafe(chess, row, col, n)) {

                chess[row][col] = 1;

                solve(chess, row + 1, n, ans);

                // Backtracking
                chess[row][col] = 0;
            }
        }
    }

    public boolean isSafe(int[][] chess, int row, int col, int n) {

        // Check upper column
        for (int i = 0; i < row; i++) {
            if (chess[i][col] == 1) {
                return false;
            }
        }

        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (chess[i][j] == 1) {
                return false;
            }
        }

        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < n; i--, j++) {

            if (chess[i][j] == 1) {
                return false;
            }
        }

        return true;
    }
}