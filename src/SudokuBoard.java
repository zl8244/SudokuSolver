import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class SudokuBoard {
    private SudokuCell[][] cells = new SudokuCell[9][9];

    public SudokuBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j] = new SudokuCell();
            }
        } 
    }

    public SudokuCell[][] getCells() {
        return cells;
    }

    public void loadBoard(int[][] arr) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j].setValue(arr[i][j]);
            }
        }
    }

    public boolean isBoardValid() {
        //Check row validity
        for (int i = 0; i < 9; i++) {
            ArrayList<Integer> currentRow = new ArrayList<>();
            for (int j = 0; j < 9; j++) {
                //If the cell's value is 0, then it is empty and should be skipped
                if (cells[i][j].getValue() == 0) {
                    continue;
                }

                if (currentRow.contains(cells[i][j].getValue())) {
                    return false;
                }
                currentRow.add(cells[i][j].getValue());
            }
        }

        //Check column validity
        for (int i = 0; i < 9; i++) {
            ArrayList<Integer> currentCol = new ArrayList<>();
            for (int j = 0; j < 9; j++) {
                //If the cell's value is 0, then it is empty and should be skipped
                if (cells[j][i].getValue() == 0) {
                    continue;
                }

                if (currentCol.contains(cells[j][i].getValue())) {
                    return false;
                }
                currentCol.add(cells[j][i].getValue());
            }
        }

        //Check box(3x3 boxes, 1-9, no repeat) validity
        //Row and Column validity should already have been checked before
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                ArrayList<Integer> currentBox = new ArrayList<>();

                // Iterate through the 3x3 box
                for (int k = i; k < i + 3; k++) {
                    for (int l = j; l < j + 3; l++) {
                        //If the cell's value is 0, then it is empty and should be skipped
                        if (cells[k][l].getValue() == 0) {
                            continue;
                        }
                        
                        if (currentBox.contains(cells[k][l].getValue())) {
                            return false;
                        }
                        currentBox.add(cells[k][l].getValue());
                    }
                }
            }
        }

        return true;
    }

    public void setAllPossibleAnswers() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (cells[row][col].getValue() == 0) {
                    for (int i = 1; i <= 9; i++) {
                        cells[row][col].setValue(i);
                        if(isBoardValid()) {
                            cells[row][col].addPossibleAnswer(i);
                        }
                        cells[row][col].setValue(0);
                    }
                }
            }
        }
    }

    public void solve() {
        setAllPossibleAnswers();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if(cells[i][j].getPossibleAnswers().size() == 1) {
                    int value = cells[i][j].getPossibleAnswers().get(0);
                    cells[i][j].setValue(value);
                }
            }
        }
    }

    public String toString() {
        String boardString = "";
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                boardString += cells[i][j].getValue();
            }
            boardString += '\n';
        }
        
        //Remove the last \n from the string, just for better looking output
        boardString = boardString.substring(0, boardString.length()-1);
        
        return boardString;
    }
}