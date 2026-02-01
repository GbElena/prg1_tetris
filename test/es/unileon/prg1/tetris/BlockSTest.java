package es.unileon.prg1.tetris;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


import org.junit.Before;


public class BlockSTest {

    private BlockS blockS;

    @Before
    public void setUp(){
        
        blockS = new BlockS();

    }

  
    @Test
    public void testGetRows(){

        assertEquals(2,blockS.getRows());

    }

    @Test
    public void testGeColumns() {

        assertEquals(3,blockS.getColumns());

    }

    @Test
    public void testGetPiece(){

        assertEquals(blockS.piece,blockS.getPiece());

    }

    @Test
    public void testGet(){

        assertEquals(0,blockS.get(0, 0));
        assertEquals(1,blockS.get(0, 1));
        assertEquals(1,blockS.get(0, 2));
        assertEquals(1,blockS.get(1, 0));
        assertEquals(1,blockS.get(1, 1));
        assertEquals(0,blockS.get(1, 2));

    }

    @Test
    public void testSpinLeft(){
        
        assertEquals(0,blockS.spinLeft(0,5));

        assertEquals(3, blockS.getRows());
        assertEquals(2, blockS.getColumns());

        assertEquals(1,blockS.get(0, 0));
        assertEquals(1,blockS.get(1, 0));
        assertEquals(0,blockS.get(2, 0));
        assertEquals(0,blockS.get(0, 1));
        assertEquals(1,blockS.get(1, 1));
        assertEquals(1,blockS.get(2, 1));

        assertEquals(2,blockS.spinLeft(6,5));
;

    }

    @Test
    public void testSpinRight(){
        
        assertEquals(0,blockS.spinRight(0,5));

        assertEquals(3, blockS.getRows());
        assertEquals(2, blockS.getColumns());

        assertEquals(1,blockS.get(0, 0));
        assertEquals(1,blockS.get(1, 0));
        assertEquals(0,blockS.get(2, 0));
        assertEquals(0,blockS.get(0, 1));
        assertEquals(1,blockS.get(1, 1));
        assertEquals(1,blockS.get(2, 1));

        assertEquals(2,blockS.spinRight(6,5));
    }

    @Test
    public void testToString(){

        assertEquals("   S S \n" + //
                     " S S   "
                     , this.blockS.toString());

        assertEquals("     S S \n" + 
                     "   S S   \n" , this.blockS.toStringBlock(1));

        
    }
    @Test
      public void TestPoints(){
      assertEquals(4, blockS.piece.getPoints());
      
      }


}
