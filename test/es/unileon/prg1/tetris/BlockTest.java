package es.unileon.prg1.tetris;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


import org.junit.Before;


public class BlockTest {
    private Block block;

    @Before
    public void setUp() {
        
        block = new Block();
    }

  
    @Test
    public void testGetRows() {
        assertEquals(2,block.getRows());
    }

    @Test
    public void testGeColumns() {
        assertEquals(2,block.getColumns());
    }

    @Test
    public void testGetPiece() {
        assertEquals(block.piece,block.getPiece());
    }

    @Test
    public void testGet(){
        assertEquals(1,block.get(0, 0));
        assertEquals(1,block.get(0, 1));
        assertEquals(1,block.get(1, 0));
        assertEquals(1,block.get(1, 1));
    }

    @Test
    public void testSpinLeft() {
        
        assertEquals(0,block.spinLeft(0,5));

        assertEquals(1, block.get(0, 0));
        assertEquals(1, block.get(0, 1));
        assertEquals(1, block.get(1, 0));
        assertEquals(1, block.get(1, 1));

        assertEquals(3,block.spinLeft(6,5));
    }

     @Test
    public void testSpinRight() {
        
       assertEquals(0,block.spinRight(0,5));

        assertEquals(1, block.get(0, 0));
        assertEquals(1, block.get(0, 1));
        assertEquals(1, block.get(1, 0));
        assertEquals(1, block.get(1, 1));

        assertEquals(3,block.spinRight(6,5));
    }

    @Test
    public void tesToStringBlock(){
        assertEquals(" O O \n" + 
                    " O O "
                        , this.block.toString());
         assertEquals("   O O \n" +
                      "   O O \n",block.toStringBlock(1));
    }

    


}
