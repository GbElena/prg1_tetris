package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 *  La clase BlockJ se encarga de la creación del bloque J.
 *  Hereda de la clase Block.
 *
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García
 */

public class BlockJ extends Block{
    
    private static final Logger logger = LogManager.getLogger(BlockJ.class);
    

    /**
     * Se crea el constructor de BlockJ, donde se crea el bloque J.
     *
     * @see Piece El bloque esta compuesto de pieces.
     * @see Color Se usa la clase Color para asignar o no un color a la pieza.
     */

    public BlockJ() {
        logger.info("Se ha creado un nuevo bloque BlockJ");
        this.piece = new Piece(Color.BLUE,"J",2);
        this.block = new ArrayMxN(3, 2);
        this.block.set(0, 0, 0);
        this.block.set(0, 1, 1);
        this.block.set(1, 0, 0);
        this.block.set(1, 1, 1);
        this.block.set(2, 0, 1);
        this.block.set(2, 1, 1);
    }
}
