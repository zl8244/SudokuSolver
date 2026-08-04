public class SudokuBoard {
    private int[][] displayBoard = new int[9][9];

    // Not sure if this is needed
    // May just end up being a check for if the cell has the variable set 
    private boolean[][] answeredBoard = new boolean[9][9];

    // Translation of box indicies to sudoku format:
    // 012
    // 345
    // 678
    private SudokuBox[] boxes = new SudokuBox[9];

    public SudokuBoard() {
        for (int i = 0; i < boxes.length; i++) {
            boxes[i] = new SudokuBox();
        } 
    }

    public int[][] getDisplayBoard() {
        return displayBoard;
    }

    public SudokuBox getSudokuBox(int idx) {
        return boxes[idx];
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

    public boolean isBoardValid() {
        for(SudokuBox box : boxes) {
            if(!box.checkBoxValidity()) {
                return false;
            }
        }

        // TODO Add in rows and columns checks

        return true;
    }

    // TODO: Set up the checks for rows and columns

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