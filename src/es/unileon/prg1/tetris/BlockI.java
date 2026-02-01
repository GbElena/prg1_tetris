package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 *  La clase BlockI se encarga de la creación del bloque I.
 *  Hereda de la clase Block.
 *
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García
 */

public class BlockI extends Block {

    private static final Logger logger = LogManager.getLogger(BlockI.class);

     /**
     * Se crea el constructor de BlockI, donde se crea el bloque I.
     *
     * @see Piece El bloque esta compuesto de pieces.
     * @see Color Se usa la clase Color para asignar o no un color a la pieza.
     */

    public BlockI() {
        logger.info("Se ha creado un nuevo bloque BlockI");
        this.piece = new Piece(Color.CYAN, "I",1);
        this.block = new ArrayMxN(4, 1);
        this.block.set(0, 0, 1);
        this.block.set(1, 0, 1);
        this.block.set(2, 0, 1);
        this.block.set(3, 0, 1);


    }
}
