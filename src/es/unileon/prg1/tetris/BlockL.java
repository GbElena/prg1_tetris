package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
/**
 *  La clase BlockL se encarga de la creación del bloque L.
 *  Hereda de la clase Block.
 *
 * @version 1.0
 * @author GRUPO 6N  Jimena Onrubia     Elena Garcia 
 */

public class BlockL extends Block{

    private static final Logger logger = LogManager.getLogger(BlockL.class);

    /**
     * Se crea el constructor de BlockL, donde se crea el bloque L.
     *
     * @see Piece El bloque esta compuesto de pieces.
     * @see Color Se usa la clase Color para asignar o no un color a la pieza.
     */

    public BlockL() {
        logger.info("Se ha creado un nuevo bloque BlockL");
        this.piece = new Piece(Color.WHITE,"L",2);
        this.block = new ArrayMxN(3, 2);
        this.block.set(0, 0, 1);
        this.block.set(0, 1, 0);
        this.block.set(1, 0, 1);
        this.block.set(1, 1, 0);
        this.block.set(2, 0, 1);
        this.block.set(2, 1, 1);
    }
}
