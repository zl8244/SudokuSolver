public class Main {
    public static void main(String[] args) {
        SudokuBoard sudokuBoard = new SudokuBoard();
        int[][] arr = {
            {0,2,3,4,5,6,7,8,9},
            {4,5,6,7,8,9,0,2,3},
            {7,8,9,0,2,3,4,5,6},
            {2,3,4,5,6,7,8,9,0},
            {5,6,7,8,9,0,2,3,4},
            {8,9,0,2,3,4,5,6,7},
            {3,4,5,6,7,8,9,0,2},
            {6,7,8,9,0,2,3,4,5},
            {9,0,2,3,4,5,6,7,8}
        };
        sudokuBoard.loadBoard(arr);
        sudokuBoard.solve();
        System.out.println(sudokuBoard);
        System.out.println(sudokuBoard.isBoardValid());
    }
}
