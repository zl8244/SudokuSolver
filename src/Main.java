import java.io.File;

public class Main {
    public static void main(String[] args) {
        SudokuBoard sudokuBoard = new SudokuBoard();
        File filename = new File("../test_cases/onePossibleExample.txt");
        sudokuBoard.loadBoard(filename);

        System.out.println(sudokuBoard);

        System.out.println(sudokuBoard.isBoardValid());
    }
}
