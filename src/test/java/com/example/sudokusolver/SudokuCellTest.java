package com.example.sudokusolver;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuCellTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void testGetValue() {
        SudokuCell cell = new SudokuCell();
        assertEquals(0, cell.getValue());
    }

    @Test
    void testGetPossibleAnswers() {
        SudokuCell cell = new SudokuCell();
        assertNotNull(cell.getPossibleAnswers());
        assertEquals(0, cell.getPossibleAnswers().size());
    }

    @Test
    void testSetValue() {
        SudokuCell cell = new SudokuCell();
        cell.setValue(9999);
        assertEquals(9999, cell.getValue());
    }

    @Test
    void testAddPossibleAnswer() {
        SudokuCell cell = new SudokuCell();
        cell.addPossibleAnswer(1);
        assertNotNull(cell.getPossibleAnswers());
        assertEquals(1, cell.getPossibleAnswers().size());
        assertEquals(1, cell.getPossibleAnswers().get(0));
    }
}