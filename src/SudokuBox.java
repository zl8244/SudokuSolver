public class SudokuBox {
    private SudokuCell[] box = new SudokuCell[9];
    
    public SudokuCell getSudokuCell(int idx) {
        return box[idx];
    }

    // TODO: Set up check that the box can only contain one of each number
    // Basically a more roundabout way of making a box a Set
    // Might look into making the box a Set, depending on how Sets treat objects
    // Could be just a comparator override to check the final answer for the cells
}
