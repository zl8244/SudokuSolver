import java.util.ArrayList;

public class SudokuCell {
    private int value;
    private ArrayList<Integer> possibleAnswers;

    public SudokuCell() {
        this.value = 0;
        this.possibleAnswers = new ArrayList<>();
    }

    public SudokuCell(int value) {
        this.value = value;
        this.possibleAnswers = null;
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

    public void addPossibileAnswer(int answer) {
        possibleAnswers.add(answer);
    }
}
