package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
/**
 *  La clase BlockS se encarga de la creación del bloque S.
 *  Hereda de la clase Block.
 *
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García 
 */

public class BlockS extends Block{

    private static final Logger logger = LogManager.getLogger(BlockS.class);

    /**
     * Se crea el constructor de BlockS, donde se crea el bloque S.
     *
     * @see Piece El bloque esta compuesto de pieces.
     * @see Color Se usa la clase Color para asignar o no un color a la pieza.
     */

    public BlockS() {
        logger.info("Se ha creado un nuevo bloque BlockS");
        this.piece = new Piece(Color.RED,"S",4);
        this.block = new ArrayMxN(2, 3);
        this.block.set(0, 0, 0);
        this.block.set(0, 1, 1);
        this.block.set(0, 2, 1);
        this.block.set(1, 0, 1);
        this.block.set(1, 1, 1);
        this.block.set(1, 2, 0);
    }
}
