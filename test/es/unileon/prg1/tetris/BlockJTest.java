package es.unileon.prg1.tetris;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


import org.junit.Before;


public class BlockJTest {

    private BlockJ blockJ;

    @Before
    public void setUp(){
        
        blockJ = new BlockJ();

    }

  
    @Test
    public void testGetRows(){

        assertEquals(3,blockJ.getRows());

    }

    @Test
    public void testGeColumns() {

        assertEquals(2,blockJ.getColumns());

    }

    @Test
    public void testGetPiece(){

        assertEquals(blockJ.piece,blockJ.getPiece());

    }


    @Test
    public void testGet(){

        assertEquals(0,blockJ.get(0, 0));
        assertEquals(1,blockJ.get(0, 1));
        assertEquals(0,blockJ.get(1, 0));
        assertEquals(1,blockJ.get(1, 1));
        assertEquals(1,blockJ.get(2, 0));
        assertEquals(1,blockJ.get(2, 1));

    }

    @Test
    public void testSpinLeft(){
        
        assertEquals(0,blockJ.spinLeft(0,5));

        assertEquals(2, blockJ.getRows());
        assertEquals(3, blockJ.getColumns());

        assertEquals(1,blockJ.get(0, 0));
        assertEquals(1,blockJ.get(0, 1));
        assertEquals(1,blockJ.get(0, 2));
        assertEquals(0,blockJ.get(1, 0));
        assertEquals(0,blockJ.get(1,1));
        assertEquals(1,blockJ.get(1, 2));
        

        assertEquals(3,blockJ.spinLeft(6,5));
    }

    @Test
    public void testSpinRight(){
        
        assertEquals(0,blockJ.spinRight(0,5));

        assertEquals(2, blockJ.getRows());
        assertEquals(3, blockJ.getColumns());

        assertEquals(1,blockJ.get(0, 0));
        assertEquals(0,blockJ.get(0, 1));
        assertEquals(0,blockJ.get(0, 2));
        assertEquals(1,blockJ.get(1, 0));
        assertEquals(1,blockJ.get(1,1));
        assertEquals(1,blockJ.get(1, 2));


        assertEquals(3,blockJ.spinRight(6,5));


    }


    @Test
    public void testToString(){

        assertEquals("   J \n" + 
                     "   J \n" +
                     " J J "  , this.blockJ.toString());

        assertEquals("     J \n" + 
                     "     J \n" +
                     "   J J \n"  , this.blockJ.toStringBlock(1));



        
    }

    @Test
      public void TestPoints(){
      assertEquals(2, blockJ.piece.getPoints());
      
      }

}