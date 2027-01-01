package com.example.sudokusolver;

import java.util.ArrayList;

public class SudokuBoard {
    private final SudokuCell[][] cells = new SudokuCell[9][9];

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

    public void loadBoard(String board) {
        if (board == null) {
            throw new IllegalArgumentException("Board input cannot be null.");
        }
        if (board.length() != 81) {
            throw new IllegalArgumentException("Board input must contain exactly 81 digits.");
        }

        for (int i = 0; i < board.length(); i++) {
            char digit = board.charAt(i);
            if (digit < '0' || digit > '9') {
                throw new IllegalArgumentException("Board input can only contain digits.");
            }
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j].setValue(board.charAt(i * 9 + j) - '0');
            }
        }
    }

    public boolean isBoardValid() {
        // Check row validity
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

        // Check column validity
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

        // Check box(3x3 boxes, 1-9, no repeat) validity
        // Row and Column validity should already have been checked before
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                ArrayList<Integer> currentBox = new ArrayList<>();

                // Iterate through the 3x3 box
                for (int k = i; k < i + 3; k++) {
                    for (int l = j; l < j + 3; l++) {
                        // If the cell's value is 0, then it is empty and should be skipped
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
                    cells[row][col].getPossibleAnswers().clear();
                    for (int i = 1; i <= 9; i++) {
                        cells[row][col].setValue(i);
                        if (isBoardValid()) {
                            cells[row][col].addPossibleAnswer(i);
                        }
                        cells[row][col].setValue(0);
                    }
                }
            }
        }
    }

    private boolean solveDFS(int row, int col) {
        if (row == 8 && col == 9) {
            return true;
        }

        if (col == 9) {
            row++;
            col = 0;
        }

        if (cells[row][col].getValue() != 0) {
            return solveDFS(row, col + 1);
        }

        for (int possibleAnswer: cells[row][col].getPossibleAnswers()) {
            cells[row][col].setValue(possibleAnswer);
            if(isBoardValid()) {
                if(solveDFS(row, col+1)) {
                    return true;
                }
            }
            cells[row][col].setValue(0);
        }

        return false;
    }

    public void solve() {
        setAllPossibleAnswers();

        int row = 0;
        // Cells with only one possible answer are basically already solved, just need to fill in the blanks
        while (row < 9) {
            for (int col = 0; col < 9; col++) {
                if (cells[row][col].getPossibleAnswers().size() == 1) {
                    int value = cells[row][col].getPossibleAnswers().get(0);
                    cells[row][col].setValue(value);
                    cells[row][col].getPossibleAnswers().clear();
                    setAllPossibleAnswers();
                    row = 0;
                }
            }
            row++;
        }
        
        solveDFS(0, 0);
    }

    public String toString() {
        StringBuilder boardString = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                boardString.append(cells[i][j].getValue());
            }
            boardString.append('\n');
        }
        
        // Remove the last \n from the string, just for better looking output
        boardString = new StringBuilder(boardString.substring(0, boardString.length() - 1));
        
        return boardString.toString();
    }
}