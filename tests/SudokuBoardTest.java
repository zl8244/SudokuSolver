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
        int[][] arr = {
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1}
        };
        String str = "111111111\n111111111\n111111111\n111111111\n111111111\n111111111\n111111111\n111111111\n111111111";
        board.loadBoard(arr);
        assertEquals(str, board.toString());
        
    }

    @Test
    void testIsBoardValid() {
        SudokuBoard board = new SudokuBoard();
        int[][] arr = {
            {1,2,3,4,5,6,7,8,9},
            {4,5,6,7,8,9,1,2,3},
            {7,8,9,1,2,3,4,5,6},
            {2,3,4,5,6,7,8,9,1},
            {5,6,7,8,9,1,2,3,4},
            {8,9,1,2,3,4,5,6,7},
            {3,4,5,6,7,8,9,1,2},
            {6,7,8,9,1,2,3,4,5},
            {9,1,2,3,4,5,6,7,8}
        };
        board.loadBoard(arr);
        assertTrue(board.isBoardValid());
    }
    @Test
    void testIsBoardInvalid() {
        SudokuBoard board = new SudokuBoard();
        int[][] arr = {
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,1,2,3,0,0,0},
            {0,0,0,4,5,6,0,0,0},
            {0,0,0,7,8,5,0,0,0},
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0}
        };
        board.loadBoard(arr);
        assertFalse(board.isBoardValid());
    }

    @Test
    void testSetAllPossibleAnswers() {
        SudokuBoard board = new SudokuBoard();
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
        board.loadBoard(arr);
        board.setAllPossibleAnswers();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (arr[i][j] == 0) {
                    assertEquals(1, board.getCells()[i][j].getPossibleAnswers().size());
                    assertEquals(1, board.getCells()[i][j].getPossibleAnswers().getFirst());
                }
            }
        }
    }

    // @Test
    // void testSolve() {
    // }
}