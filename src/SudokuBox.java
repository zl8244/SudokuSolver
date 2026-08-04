import java.util.HashSet;

public class SudokuBox {
    // Translation of indicies to sudoku format:
    // 012
    // 345
    // 678
    private SudokuCell[] cells = new SudokuCell[9];
    private HashSet<Integer> values = new HashSet<>();

    public SudokuBox() {
        for (int i = 0; i < cells.length; i++) {
            cells[i] = new SudokuCell();
        }
    }
    
    public SudokuCell getSudokuCell(int idx) {
        return cells[idx];
    }

    public boolean checkBoxValidity() {
        for (int i = 0; i < cells.length; i++) {
            int cellValue = cells[i].getFinalAnswer();
            if(cellValue != 0) {
                if(values.contains(cellValue)) {
                    return false;
                } else {
                    values.add(cellValue);
                }
            }
        }
        return true;
    }
}
