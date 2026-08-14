import java.util.HashSet;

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
        
        // Check rows
        // rows 0 to 2 use boxes 0 to 2
        // rows 3 to 5 use boxes 3 to 5
        // rows 6 to 8 use boxes 6 to 8
        int rowIdx = 0;
        while(rowIdx < 9) {
            HashSet<Integer> row = new HashSet<>();
            SudokuBox[] interestedBoxes = new SudokuBox[3];
            if(rowIdx <= 2) {
                interestedBoxes[0] = boxes[0];
                interestedBoxes[1] = boxes[1];
                interestedBoxes[2] = boxes[2];
                
                switch (rowIdx) {
                    case 0:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 0; j < 3; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 1:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 3; j < 6; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 2:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 6; j < 9; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        break;
                }
            } else if(rowIdx <= 5) {
                interestedBoxes[0] = boxes[3];
                interestedBoxes[1] = boxes[4];
                interestedBoxes[2] = boxes[5];

                switch (rowIdx) {
                    case 3:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 0; j < 3; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 4:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 3; j < 6; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 5:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 6; j < 9; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        break;
                }
            } else {
                interestedBoxes[0] = boxes[6];
                interestedBoxes[1] = boxes[7];
                interestedBoxes[2] = boxes[8];

                switch (rowIdx) {
                    case 6:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 0; j < 3; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 7:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 3; j < 6; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 8:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 6; j < 9; j++) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(row.contains(value)) {
                                        return false;
                                    } else {
                                        row.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        break;
                }
            }
            rowIdx++;
        }

        // Check columns
        // columns 0 to 2 use boxes 0,3,6
        // columns 3 to 5 use boxes 1,4,7
        // columns 6 to 8 use boxes 2,5,8
        int columnIdx = 0;
        while(columnIdx < 9) {
            HashSet<Integer> column = new HashSet<>();
            SudokuBox[] interestedBoxes = new SudokuBox[3];
            if(columnIdx <= 2) {
                interestedBoxes[0] = boxes[0];
                interestedBoxes[1] = boxes[3];
                interestedBoxes[2] = boxes[6];

                switch (columnIdx) {
                    case 0:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 0; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 1:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 1; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 2:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 1; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                
                    default:
                        break;
                }
            } else if(columnIdx <= 5) {
                interestedBoxes[0] = boxes[1];
                interestedBoxes[1] = boxes[4];
                interestedBoxes[2] = boxes[7];

                switch (columnIdx) {
                    case 3:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 0; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 4:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 1; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 5:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 1; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                
                    default:
                        break;
                }
            } else {
                interestedBoxes[0] = boxes[2];
                interestedBoxes[1] = boxes[5];
                interestedBoxes[2] = boxes[8];
                switch (columnIdx) {
                    case 6:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 0; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 7:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 1; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                    
                    case 8:
                        for(int i = 0; i < 3; i++) {
                            for(int j = 1; j < 9; j+=3) {
                                int value = interestedBoxes[i].getSudokuCell(j).getFinalAnswer();
                                if(value != 0) {
                                    if(column.contains(value)) {
                                        return false;
                                    } else {
                                        column.add(value);
                                    }
                                }
                            }
                        }
                        break;
                
                    default:
                        break;
                }
            }
            columnIdx++;
        }

        return true;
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