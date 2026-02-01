package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
/**
 *  La clase BlockT se encarga de la creación del bloque T.
 *  Hereda de la clase Block.
 *
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García 
 */

public class BlockT extends Block{

    private static final Logger logger = LogManager.getLogger(BlockT.class);

    /**
     * Se crea el constructor de BlockT, donde se crea el bloque T.
     *
     * @see Piece El bloque esta compuesto de pieces.
     * @see Color Se usa la clase Color para asignar o no un color a la pieza.
     */

    public BlockT() {
        logger.info("Se ha creado un nuevo bloque BlockT");
        this.piece = new Piece(Color.MAGENTA,"T",3);
        this.block = new ArrayMxN(2, 3);
        this.block.set(0, 0, 1);
        this.block.set(0, 1, 1);
        this.block.set(0, 2, 1);
        this.block.set(1, 0, 0);
        this.block.set(1, 1, 1);
        this.block.set(1, 2, 0);
    }
}
