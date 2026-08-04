import java.util.HashSet;

public class SudokuCell {
    private int finalAnswer;
    private HashSet<Integer> possibleAnswers = new HashSet<>();

    public SudokuCell() {
        finalAnswer = 0;
    }

    public int getFinalAnswer() {
        return finalAnswer;
    }

    public void setFinalAnswer(int value) {
        finalAnswer = value;
    }

    public void addPossibileAnswer(int answer) {
        possibleAnswers.add(answer);
    }
}
