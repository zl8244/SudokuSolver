public class SudokuBoard {
    private int[][] board = new int[9][9];

    public int[][] getBoard() {
        return board;
    }
    
    public void setBoard(int x, int y, int value) {
        board[x][y] = value;
    }

    public String toString() {
        String boardString = "";
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                boardString += board[i][j];
            }
            boardString += '\n';
        }
        return boardString;
    }
}