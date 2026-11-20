import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class SudokuBoard {
    private int[][] board = new int[9][9];

    private SudokuCell[][] cells = new SudokuCell[9][9];

    public SudokuBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j] = new SudokuCell();
            }
        } 
    }

    public int[][] getBoard() {
        return board;
    }

    //Temporary code for dev purposes
    //Final product may load the board a different way
    //Regardless, I don't want to have to type out a whole sudoku board every time I want to test something
    public void loadBoard(File filename) {
        try (Scanner reader = new Scanner(filename)) {
            int rowIdx = 0;
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                for (int i = 0; i < 9; i++) {
                    cells[rowIdx][i].setValue(data.charAt(i) - '0');
                }
                rowIdx++;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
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
        
    }

    public void solve() {
        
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