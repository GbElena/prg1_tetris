package es.unileon.prg1.tetris;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class BoardTest {
    private Board board;

    @Before
    public void setUp() {
        this.board = new Board(5, 6);
    }

    @Test
    public void testNoFullRow() {
        assertEquals(0, board.clearFullRows());
    }

    @Test
    public void testToStringEmptyBoard() {
        assertEquals("│            │\n" + //
                "│            │\n" + //
                "│            │\n" + //
                "│            │\n" + //
                "│            │\n" + //
                "└────────────┘\n"
        , board.toStringBoard());
    }

    @Test
    public void testDrop() {
        board.drop(0, new Block());
        assertEquals("│            │\n" + //
                "│            │\n" + //
                "│            │\n" + //
                "│O O         │\n" + //
                "│O O         │\n" + //
                "└────────────┘\n"
                , board.toStringBoard());
        board.drop(2, new Block());
        assertEquals("│            │\n" + //
                        "│            │\n" + //
                        "│            │\n" + //
                        "│O O O O     │\n" + //
                        "│O O O O     │\n" + //
                        "└────────────┘\n"
                , board.toStringBoard());
        board.drop(4, new BlockL());
        assertEquals("│            │\n" + //
                        "│            │\n" + //
                        "│        L   │\n" + //
                        "│O O O O L   │\n" + //
                        "│O O O O L L │\n" + //
                        "└────────────┘\n"
                , board.toStringBoard());
        board.drop(5, new BlockI());
        assertEquals("│          I │\n" + //
                        "│          I │\n" + //
                        "│        L I │\n" + //
                        "│O O O O L I │\n" + //
                        "│O O O O L L │\n" + //
                        "└────────────┘\n"
                , board.toStringBoard());
    }

    @Test
    public void testClearFullRows() {
        board.drop(0, new Block());
        board.drop(2, new Block());
        board.drop(4, new BlockL());
        assertEquals(8, board.clearFullRows());
        board.drop(0, new Block());
        board.drop(2, new Block());
        board.drop(5, new BlockI());
        assertEquals(7, board.clearFullRows());
    }
    
    @Test
      public void testToPoints(){
      board.drop(0, new Block());
        board.drop(2, new Block());
        board.drop(4, new BlockL());

        assertEquals(8, board.clearFullRows());
     }
    
}
