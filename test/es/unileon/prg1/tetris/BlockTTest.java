package es.unileon.prg1.tetris;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


import org.junit.Before;


public class BlockTTest {

    private BlockT blockT;

    @Before
    public void setUp(){
        
        blockT = new BlockT();

    }

  
    @Test
    public void testGetRows(){

        assertEquals(2,blockT.getRows());

    }

    @Test
    public void testGeColumns() {

        assertEquals(3,blockT.getColumns());

    }

    @Test
    public void testGetPiece(){

        assertEquals(blockT.piece,blockT.getPiece());

    }

    @Test
    public void testGet(){

        assertEquals(1,blockT.get(0, 0));
        assertEquals(1,blockT.get(0, 1));
        assertEquals(1,blockT.get(0, 2));
        assertEquals(0,blockT.get(1, 0));
        assertEquals(1,blockT.get(1, 1));
        assertEquals(0,blockT.get(1, 2));

    }

    @Test
    public void testSpinLeft(){
        
        assertEquals(0,blockT.spinLeft(0,5));

        assertEquals(3, blockT.getRows());
        assertEquals(2, blockT.getColumns());

        assertEquals(1,blockT.get(0, 0));
        assertEquals(1,blockT.get(1, 0));
        assertEquals(1,blockT.get(2, 0));
        assertEquals(0,blockT.get(0, 1));
        assertEquals(1,blockT.get(1, 1));
        assertEquals(0,blockT.get(2, 1));

        assertEquals(3,blockT.spinLeft(5,6));


    }

    @Test
    public void testSpinRight(){
        
        assertEquals(0,blockT.spinRight(0,5));

        assertEquals(3, blockT.getRows());
        assertEquals(2, blockT.getColumns());

        assertEquals(0,blockT.get(0, 0));
        assertEquals(1,blockT.get(1, 0));
        assertEquals(0,blockT.get(2, 0));
        assertEquals(1,blockT.get(0, 1));
        assertEquals(1,blockT.get(1, 1));
        assertEquals(1,blockT.get(2, 1));

        assertEquals(2,blockT.spinRight(6,5));

    }

    @Test
    public void testToString(){

        assertEquals(" T T T \n" + //
                     "   T   "
                     , this.blockT.toString());

        assertEquals("   T T T \n" + 
                     "     T   \n" , this.blockT.toStringBlock(1));
        
    }
    @Test
      public void TestPoints(){
      assertEquals(3, blockT.piece.getPoints());
      
      }

}