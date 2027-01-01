package com.example.sudokusolver;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("Enter the Sudoku board as a single line of 81 digits (0 for empty cells)");
                System.out.println("Or enter 'q' to quit.");

                if (!scanner.hasNextLine()) {
                    break;
                }

                String input = scanner.nextLine();
                if (input.trim().equalsIgnoreCase("q")) {
                    break;
                }

                SudokuBoard sudokuBoard = new SudokuBoard();
                try {
                    sudokuBoard.loadBoard(input);
                    System.out.println("Solving...");
                    sudokuBoard.solve();
                    System.out.println("Solved Sudoku Board:");
                    System.out.println(sudokuBoard);
                } catch (IllegalArgumentException exception) {
                    System.out.println("Invalid board: " + exception.getMessage());
                }
            }
        }
    }
}
