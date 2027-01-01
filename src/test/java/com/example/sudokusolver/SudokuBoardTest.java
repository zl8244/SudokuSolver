package com.example.sudokusolver;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuBoardTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void testLoadBoard() {
        SudokuBoard board = new SudokuBoard();
        String str = "111111111\n111111111\n111111111\n111111111\n111111111\n111111111\n111111111\n111111111\n111111111";
        board.loadBoard(
            "111111111" + "111111111" + "111111111" +
            "111111111" + "111111111" + "111111111" +
            "111111111" + "111111111" + "111111111"
        );
        assertEquals(str, board.toString());
    }

    @Test
    void testLoadBoardRejectsInvalidInput() {
        SudokuBoard board = new SudokuBoard();
        StringBuilder badInput1 = new StringBuilder();
        StringBuilder badInput2 = new StringBuilder();
        StringBuilder badInput3 = new StringBuilder();

        for (int i = 0; i < 80; i++) {
            badInput1.append("1");
        }
        for (int i = 0; i < 82; i++) {
            badInput2.append("1");
        }
        for (int i = 0; i < 80; i++) {
            badInput3.append("1");
        }
        badInput3.append("x");

        assertThrows(IllegalArgumentException.class, () -> board.loadBoard(null));
        assertThrows(IllegalArgumentException.class, () -> board.loadBoard(badInput1.toString()));
        assertThrows(IllegalArgumentException.class, () -> board.loadBoard(badInput2.toString()));
        assertThrows(IllegalArgumentException.class, () -> board.loadBoard(badInput3.toString()));
    }

    @Test
    void testIsBoardValid() {
        SudokuBoard board = new SudokuBoard();
        board.loadBoard(
            "123456789" + "456789123" + "789123456" +
            "234567891" + "567891234" + "891234567" +
            "345678912" + "678912345" + "912345678"
        );
        assertTrue(board.isBoardValid());
    }

    @Test
    void testIsBoardInvalid() {
        SudokuBoard board = new SudokuBoard();
        board.loadBoard(
            "000000000" + "000000000" + "000000000" +
            "000123000" + "000456000" + "000785000" +
            "000000000" + "000000000" + "000000000"
        );
        assertFalse(board.isBoardValid());
    }

    @Test
    void testSetAllPossibleAnswers() {
        SudokuBoard board = new SudokuBoard();
        board.loadBoard(
            "023456789" + "456789023" + "789023456" +
            "234567890" + "567890234" + "890234567" +
            "345678902" + "678902345" + "902345678"
        );
        board.setAllPossibleAnswers();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board.getCells()[i][j].getValue() == 0) {
                    assertEquals(1, board.getCells()[i][j].getPossibleAnswers().size());
                    assertEquals(1, board.getCells()[i][j].getPossibleAnswers().get(0));
                }
            }
        }
    }

    @Test
    void testSolve() {
        SudokuBoard board = new SudokuBoard();
        board.loadBoard(
            "530070000" + "600195000" + "098000060" +
            "800060003" + "400803001" + "700020006" +
            "060000280" + "000419005" + "000080079"
        );
        board.solve();
        
        SudokuBoard answerBoard = new SudokuBoard();
        answerBoard.loadBoard(
            "534678912" + "672195348" + "198342567" +
            "859761423" + "426853791" + "713924856" +
            "961537284" + "287419635" + "345286179"
        );

        assertTrue(board.isBoardValid());
        assertTrue(answerBoard.isBoardValid());
        assertEquals(answerBoard.toString(), board.toString());
    }
}