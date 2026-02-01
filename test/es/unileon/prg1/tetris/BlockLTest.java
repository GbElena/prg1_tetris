package es.unileon.prg1.tetris;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


import org.junit.Before;


public class BlockLTest {

    private BlockL blockL;

    @Before
    public void setUp(){
        
        blockL = new BlockL();

    }

  
    @Test
    public void testGetRows(){

        assertEquals(3,blockL.getRows());

    }

    @Test
    public void testGeColumns() {

        assertEquals(2,blockL.getColumns());

    }

    @Test
    public void testGetPiece(){

        assertEquals(blockL.piece,blockL.getPiece());

    }

    @Test
    public void testGet(){

        assertEquals(1,blockL.get(0, 0));
        assertEquals(0,blockL.get(0, 1));
        assertEquals(1,blockL.get(1, 0));
        assertEquals(0,blockL.get(1, 1));
        assertEquals(1,blockL.get(2, 0));
        assertEquals(1,blockL.get(2, 1));

    }

    @Test
    public void testSpinLeft(){
        
        assertEquals(0,blockL.spinLeft(0,5));

        assertEquals(2, blockL.getRows());
        assertEquals(3, blockL.getColumns());

        assertEquals(0,blockL.get(0, 0));
        assertEquals(0,blockL.get(0, 1));
        assertEquals(1,blockL.get(0, 2));
        assertEquals(1,blockL.get(1, 0));
        assertEquals(1,blockL.get(1,1));
        assertEquals(1,blockL.get(1, 2));

        assertEquals(3,blockL.spinLeft(6,5));

    }

    @Test
    public void testSpinRight(){
        
        assertEquals(0,blockL.spinRight(0,5));

        assertEquals(2, blockL.getRows());
        assertEquals(3, blockL.getColumns());

        assertEquals(1,blockL.get(0, 0));
        assertEquals(1,blockL.get(0, 1));
        assertEquals(1,blockL.get(0, 2));
        assertEquals(1,blockL.get(1, 0));
        assertEquals(0,blockL.get(1,1));
        assertEquals(0,blockL.get(1, 2));

        assertEquals(3,blockL.spinRight(6,5));

    }

    @Test
    public void testToString(){

        assertEquals(" L   \n" + 
                     " L   \n" + 
                     " L L "
                     , this.blockL.toString());

        assertEquals("   L   \n" + 
                     "   L   \n" + 
                     "   L L \n" , this.blockL.toStringBlock(1));

        
    }
    @Test
      public void TestPoints(){
      assertEquals(2, blockL.piece.getPoints());
      
      }

}
