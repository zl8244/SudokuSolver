package com.example.sudokusolver;

import java.util.ArrayList;

public class SudokuCell {
    private int value;
    private final ArrayList<Integer> possibleAnswers;

    public SudokuCell() {
        this.value = 0;
        this.possibleAnswers = new ArrayList<>();
    }

    public int getValue() {
        return value;
    }

    public ArrayList<Integer> getPossibleAnswers() {
        return possibleAnswers;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void addPossibleAnswer(int answer) {
        possibleAnswers.add(answer);
    }
}
