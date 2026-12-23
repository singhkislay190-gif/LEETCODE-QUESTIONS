
class Solution {

    public void solveSudoku(char[][] board) {

        solve(board);
    }

    public boolean solve(char[][] board) {

        // Check every row
        for (int row = 0; row < 9; row++) {

            // Check every column
            for (int col = 0; col < 9; col++) {

                // Find an empty cell
                if (board[row][col] == '.') {

                    // Try digits from 1 to 9
                    for (char num = '1'; num <= '9'; num++) {

                        if (isValid(board, row, col, num)) {

                            // Place the number
                            board[row][col] = num;

                            // Solve the remaining Sudoku
                            if (solve(board)) {
                                return true;
                            }

                            // Backtrack if solution is wrong
                            board[row][col] = '.';
                        }
                    }

                    // No number is valid
                    return false;
                }
            }
        }

        // All cells are filled
        return true;
    }

    public boolean isValid(char[][] board, int row, int col, char num) {

        for (int i = 0; i < 9; i++) {

            // Check row
            if (board[row][i] == num) {
                return false;
            }

            // Check column
            if (board[i][col] == num) {
                return false;
            }

            // Check 3x3 box
            int r = 3 * (row / 3) + i / 3;
            int c = 3 * (col / 3) + i % 3;

            if (board[r][c] == num) {
                return false;
            }
        }

        return true;
    }
}
