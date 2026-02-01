package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 *  La clase Block se encarga de la lógica de los movimientos de los bloques.
 *  Se crea un bloque O como base para utilizarlo y crear el resto de bloques.
 *
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García 
 */

public class Block {

    /**
     *  Se declaran las variables en privado.
     */

    protected ArrayMxN block;
    protected Piece piece;
    private static final Logger logger = LogManager.getLogger(Block.class);

    /**
     * Se crea el constructor de Block, que se encarga de crear el bloque O.
     *
     * @see Piece El bloque esta compuesto de pieces.
     * @see Color Se usa la clase Color para asignar o no un color a las piezas.
     */

     public Block() {
        block = new ArrayMxN(2, 2);
        this.piece = new Piece(Color.YELLOW, "O", 1);
        block.set(0, 0, 1);
        block.set(0, 1, 1);
        block.set(1, 0, 1);
        block.set(1, 1, 1);
    }

    /**
     * Método que devuelve el número de filas del bloque.
     * 
     * @return Devuelve el número de filas del bloque.
     */

     public int getRows(){
        return this.block.array.length;
    }

    /**
    * Método que devuelve el número de columnas del bloque.
    * 
    * @return Devuelve el número de columnas del bloque.
    */

    public int getColumns(){
        return this.block.array[0].length;
    }

    /**
    * Método que devuelve la pieza del bloque.
    * 
    * @return Devuelve la pieza del bloque.
    */

    public Piece getPiece(){
        return this.piece;
    }

    /**
    * Método que devuelve la el elemento que se encuentra en la fila y columna pasadas.
    * 
    * @param row: Fila del elemento que queremos obtener.
    * @param column: Columna del elemento que queremos obtener.
    *
    * @return Devuelve el elemento que se encuentra en la fila y columna pasadas.
    */

    public int get(int row, int column){
        return block.array[row][column];
    }

    /**
     * Método para girar el bloque hacia la izquierda. No devuelve nada.
     *
     * @see ArrayNxN Se utilizan los métodos spinRight y getMinArray de la clase ArrayNxN. El bloque resultado es de tipo ArrayNxN.
     *
     * @param coord Coordenada actual.
     * @param boardLenght Tamaño del board.
     *
     * @return Devuelve la coordenada en la que se coloca el bloque después de girar.
     */

    public int spinLeft(int coord,int boardLenght){
        int finalCoord = coord;
        ArrayNxN result = new ArrayNxN(this.block);
        this.block = result.spinLeft().getMinArray();

        if(coord+1 + this.block.array[0].length > boardLenght){
            finalCoord = boardLenght - this.block.array[0].length;
        }
        logger.info("Se gira el bloque hacia la izquierda.");
        return finalCoord;
    }

    /**
     * Método para girar el bloque hacia la derecha.
     *
     * @see ArrayNxN Se utilizan los métodos spinRight y getMinArray de la clase ArrayNxN. El bloque resultado es de tipo ArrayNxN.
     *
     * @param coord Coordenada actual.
     * @param boardLenght Tamaño del board.
     * 
     * @return Devuelve la coordenada en la que se coloca el bloque después de girar.
     */

    public int spinRight(int coord,int boardLenght){
        int finalCoord = coord;
        ArrayNxN result = new ArrayNxN(block);
        this.block = result.spinRight().getMinArray();

        if(coord+1 + this.block.array[0].length > boardLenght){
            finalCoord = boardLenght - this.block.array[0].length;
        }
        logger.info("Se gira el bloque hacia la derecha");
        return finalCoord;
    }

    /**
     * Método para imprimir el bloque O. Se representan los 0 como piezas vacías.
     * Se comprueba si en el bloque actual hay un 1 o un 0, en caso de ser un 0 se hace el append de la pieza vacío
     * y en caso de ser un 1 se hace el append de la pieza actual.
     *
     * @see Piece se crea una nueva pieza vacía.
     * 
     * @return Devuelve la cadena StringBuilder conteniendo el bloque.
     */
    public String toStringBlock(int coord){
        Piece empty = new Piece();
        StringBuilder blockString = new StringBuilder();

        for(int i = 0 ; i < this.block.rows() ; i++){
            blockString.append(" ");
            for(int j = 0; j < coord; j++){
                 blockString.append("  ");
            }
            for(int j = 0 ; j < this.block.columns() ; j++){

                if(block.get(i,j) == 0){

                    blockString.append(empty.toString());

                }else{

                    blockString.append(this.piece.toString());

                }
            }
            blockString.append("\n");
        }
        return blockString.toString();
    }

     /**
     * Método para imprimir el bloque O en la cordenada 0.
     *
     * @return Devuelve la cadena StringBuilder conteniendo el bloque.
     */

    public String toString() {
        Piece empty = new Piece();
        StringBuilder blockString = new StringBuilder();
        for(int i = 0 ; i < this.block.rows() ; i++){
            blockString.append(" ");
            for(int j = 0 ; j < this.block.columns() ; j++){

                if(block.get(i,j) == 0){

                    blockString.append(empty.toString());

                }else{

                    blockString.append(this.piece.toString());

                }
            }
            if (i < this.block.rows() - 1) {
                blockString.append("\n");
            }
        }
        return blockString.toString();
    }
 
}
