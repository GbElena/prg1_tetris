package es.unileon.prg1.tetris;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


import org.junit.Before;


public class BlockITest {

    private BlockI blockI;

    @Before
    public void setUp(){
        
        blockI = new BlockI();

    }

  
    @Test
    public void testGetRows(){

        assertEquals(4,blockI.getRows());

    }

    @Test
    public void testGeColumns() {

        assertEquals(1,blockI.getColumns());

    }

    @Test
    public void testGetPiece(){

        assertEquals(blockI.piece,blockI.getPiece());

    }

    @Test
    public void testSpinLeft(){
        
        assertEquals(0,blockI.spinLeft(0,5));

        assertEquals(1, blockI.getRows());
        assertEquals(4, blockI.getColumns());

        assertEquals(1, blockI.get(0, 0));
        assertEquals(1, blockI.get(0, 1));
        assertEquals(1, blockI.get(0, 2));
        assertEquals(1, blockI.get(0, 3));

        assertEquals(4,blockI.spinLeft(6,5));
    }

    @Test
    public void testSpinRight(){
        
        assertEquals(0,blockI.spinRight(0,5));

        assertEquals(1, blockI.getRows());
        assertEquals(4, blockI.getColumns());

        assertEquals(1, blockI.get(0, 0));
        assertEquals(1, blockI.get(0, 1));
        assertEquals(1, blockI.get(0, 2));
        assertEquals(1, blockI.get(0, 3));


        assertEquals(4,blockI.spinRight(6,5));
    }

    @Test
    public void testGet(){

        assertEquals(1,blockI.get(0, 0));
        assertEquals(1,blockI.get(1, 0));
        assertEquals(1,blockI.get(2, 0));
        assertEquals(1,blockI.get(3, 0));

    }

    @Test
    public void testToString(){

        assertEquals(" I \n" + 
                     " I \n" + 
                     " I \n" + 
                     " I "
                     , this.blockI.toString());

          assertEquals("   I \n" + 
                       "   I \n" + 
                       "   I \n" + 
                       "   I \n" , this.blockI.toStringBlock(1));

        
    }
    
      @Test
      public void TestPoints(){
      assertEquals(1, blockI.piece.getPoints());
      
      }
     

}
