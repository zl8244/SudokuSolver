public class SudokuBoard {
    private int[][] displayBoard = new int[9][9];

    // Not sure if this is needed
    // May just end up being a check for if the cell has the variable set 
    private boolean[][] answeredBoard = new boolean[9][9];

    // This should be an array of boxes
    // Each box should have an array of numbers
    // Thus kind of a 2d array?
    private SudokuBox[] board = new SudokuBox[9];

    public int[][] getDisplayBoard() {
        return displayBoard;
    }

    public SudokuBox getSudokuBox(int idx) {
        return board[idx];
    }
    
    public void setBoard(int x, int y, int value) {
        displayBoard[x][y] = value;
    }

    public void flipAnsweredBoard(int x, int y) {
        if(answeredBoard[x][y]) {
            answeredBoard[x][y] = false;
        } else {
            answeredBoard[x][y] = true;
        }
    }

    public String toString() {
        String boardString = "";
        for(int i = 0; i < displayBoard.length; i++) {
            for(int j = 0; j < displayBoard[i].length; j++) {
                boardString += displayBoard[i][j];
            }
            boardString += '\n';
        }
        return boardString;
    }
}