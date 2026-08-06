import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SudokuBoard sudokuBoard = new SudokuBoard();
        System.out.println(sudokuBoard);

        File example = new File("../test_cases/invalidBoxExample.txt");
        String exampleText = "";
        try (Scanner reader = new Scanner(example)) {
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                exampleText = exampleText + data;
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        System.out.println(exampleText);
        System.out.println();

        int exampleTextIdx = 0;
        for(int i = 0; i < 9; i++) {
            SudokuBox box = sudokuBoard.getSudokuBox(i);
            for(int j = 0; j < 9; j++) {
                SudokuCell cell = box.getSudokuCell(j);
                int value = Integer.parseInt(String.valueOf(exampleText.charAt(exampleTextIdx)));
                cell.setFinalAnswer(value);
                exampleTextIdx++;
            }
        }

        for (int i = 0; i < 9; i++) {
            SudokuBox box = sudokuBoard.getSudokuBox(i);
            for (int j = 0; j < 9; j++) {
                SudokuCell cell = box.getSudokuCell(j);
                System.out.print(cell.getFinalAnswer());
            }
            System.out.println();
        }

        System.out.println(sudokuBoard.isBoardValid());
    }
}
