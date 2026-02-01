package es.unileon.prg1.tetris;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


import org.junit.Before;


public class BlockZTest {

    private BlockZ blockZ;

    @Before
    public void setUp(){
        
        blockZ = new BlockZ();

    }

  
    @Test
    public void testGetRows(){

        assertEquals(2,blockZ.getRows());

    }

    @Test
    public void testGeColumns() {

        assertEquals(3,blockZ.getColumns());

    }

    @Test
    public void testGetPiece(){

        assertEquals(blockZ.piece,blockZ.getPiece());

    }

    @Test
    public void testGet(){

        assertEquals(1,blockZ.get(0, 0));
        assertEquals(1,blockZ.get(0, 1));
        assertEquals(0,blockZ.get(0, 2));
        assertEquals(0,blockZ.get(1, 0));
        assertEquals(1,blockZ.get(1, 1));
        assertEquals(1,blockZ.get(1, 2));

    }

    @Test
    public void testSpinLeft(){
        
        assertEquals(0,blockZ.spinLeft(0,5));

        assertEquals(3, blockZ.getRows());
        assertEquals(2, blockZ.getColumns());

        assertEquals(0,blockZ.get(0, 0));
        assertEquals(1,blockZ.get(1, 0));
        assertEquals(1,blockZ.get(2, 0));
        assertEquals(1,blockZ.get(0, 1));
        assertEquals(1,blockZ.get(1, 1));
        assertEquals(0,blockZ.get(2, 1));

        assertEquals(2,blockZ.spinLeft(6,5));
;

    }

    @Test
    public void testSpinRight(){
        
        assertEquals(0,blockZ.spinRight(0,5));
        
        assertEquals(3, blockZ.getRows());
        assertEquals(2, blockZ.getColumns());

        assertEquals(0,blockZ.get(0, 0));
        assertEquals(1,blockZ.get(1, 0));
        assertEquals(1,blockZ.get(2, 0));
        assertEquals(1,blockZ.get(0, 1));
        assertEquals(1,blockZ.get(1, 1));
        assertEquals(0,blockZ.get(2, 1));

        assertEquals(2,blockZ.spinRight(6,5));


    }

    @Test
    public void testToString(){

        assertEquals(" Z Z   \n" + 
                     "   Z Z "
                            , this.blockZ.toString());

         assertEquals("   Z Z   \n" + 
                      "     Z Z \n" , this.blockZ.toStringBlock(1));
        
    }

    @Test
      public void TestPoints(){
      assertEquals(4, blockZ.piece.getPoints());
      
      }


}
