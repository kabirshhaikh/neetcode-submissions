class TicTacToe {
    private final int[][] board;
    private final int player1;
    private final int player2;

    public TicTacToe(int n) {
        this.board = new int[n][n];

        // setting all cells as -1 because when player makes move i am going to assing that player
        // number to cell and check if either horizontal or vertical or diagonally the player won:
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = -1;
            }
        }

        this.player1 = 1;
        this.player2 = 2;
    }

    public int move(int row, int col, int player) {
        this.board[row][col] = player;
        boolean isWinner = winnerMove(row, col, player, this.board);

        if (!isWinner) {
            return 0;
        } else {
            return player;
        }
    }

    private boolean winnerMove(int row, int col, int player, int[][] board) {
        boolean win = true;

        // first i will check full cols of this row: all the values should match player:
        for (int c=0; c < board[row].length; c++) {
            if (board[row][c] != player) {
                win = false;
                break;
            }
        }

        // if all columns in this row were true win will be true so return true:
        if (win) {
            return true;
        }

        // reset win:
        win = true;

        // loop over board to check all columns in this row: allo the values should be player
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] != player) {
                win = false;
                break;
            }
        }

        // if all columns in this row had same value then that means win will be true and return
        // true:
        if (win) {
            return true;
        }

        // now check diagonal:
        if (row == col) {
            win = true;

            for (int i = 0; i < board.length; i++) {
                if (board[i][i] != player) {
                    win = false;
                    break;
                }
            }

            if (win) {
                return true;
            }
        }

        // now check anti diagonal:
        if (row + col == board.length - 1) {
            win = true;

            for (int i = 0; i < board.length; i++) {
                if (board[i][board.length - 1 - i] != player) {
                    win = false;
                    break;
                }
            }

            if (win) {
                return true;
            }
        }

        return false;
    }
}

/**
 * Your TicTacToe object will be instantiated and called as such:
 * TicTacToe obj = new TicTacToe(n);
 * int param_1 = obj.move(row,col,player);
 */

