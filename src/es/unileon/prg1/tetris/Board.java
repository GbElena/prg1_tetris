package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * La clase Board representa el tablero del Tetris.
 * Se encarga de eliminar las filas completas,colocar bloques en el tablero
 * y su representación. 
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García
 */


public class Board {

    /**
    * Se declaran las variables en privado.
    * 
    * @param board La matriz bidimensional que representa el tablero del juego.
    */

    private Piece[][] board;
    private static final Logger logger = LogManager.getLogger(Board.class);

    /** 
    * Se crea el constructor de Board que encarga de inicializar el tablero con una cantidad específica
    * de filas y columnas.
    * Se rellena el tablero con piezas vacias para simular que esta vacio en un inicio.
    *
    * @param rows    Número de filas del tablero.
    * @param columns Número de columnas del tablero.
    */

    public Board(int rows,int columns){
        this.board = new Piece[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                this.board[i][j] = new Piece();
            }
        }
        logger.info("Se ha creado un tablero con " + rows + " filas y " + columns + " columnas");

    }
    
    /**
    * Método para comprobar si una vacia esta llena.
    *
    * @param row: Fila que se quiere comprobar que esta llena.
    * @return true si la fila esta llena,false si la fila no esta llena.
    */

    private boolean fullRow(int row){
       
        for(int i = 0; i < this.board[0].length;i++){
            if(this.board[row][i].isEmpty()){
                return false;
            }
        }
        return true;
    }
    
    /**
     * Método que asigna para pieza p de la fila row los puntos.
     * 
     * @param row
     * @return points
     */

    
    private int getRowPoints(int row) {
        int points = 0;
        for (Piece p : board[row]) {
            points += p.getPoints();
        }
        return points;
    }
    /**
    * Método que desplaza hacia abajo las filas que se encuentran por encima de la fila dada.
    *
    * @param row Fila de referencia,las filas que tiene por encima seran desplazadas hacia abajo.
    */

    private void moveRows(int row) {
        for (int i = row; i > 0; i--) {
            for (int j = 0; j < this.board[0].length; j++) {
                board[i][j] = board[i - 1][j];
            }
        }
        
    }

   /**
     * Método que elimina las filas que están llenas ,desplaza las filas superiores y calcula los puntos
     * hacia abajo.
     *
     * @return Puntos resultantes al eliminar las filas.
     */

    public int clearFullRows() {
        int clearedRowsPoints = 0;
        for (int i = 0; i < this.board.length; i++) {
            if (this.fullRow(i)) {
                clearedRowsPoints = getRowPoints(i);
                moveRows(i);
                logger.info("Fila " + i + " vaciada");
            }
        }

        return clearedRowsPoints;
    }

    /**
    * Método que coloca el bloque en el tablero en las coordenadas pasadas.
    *
    * @param column: Columna de inicio para colocar las piezas del bloque.
    * @param row: Fila de inicio para colocar las piezas del bloque.
    * @param block: Bloque que se quiere colocar en el tablero.
    */
    private void placePieceOnBoard(int row, int column, Block block) {
        for (int i = 0; i < block.getRows(); i++) {
            for (int j = 0; j < block.getColumns(); j++) {
                if (block.get(i, j) == 1) {
                    board[row + i][column + j] = block.getPiece();
                }
            }
        }
    }


    /**
    * Método que verifica si un bloque colisionará con otro bloque en las cordenadas pasadas.
    *
    * @param column: Columna de inicio para comprobar la colisión.
    * @param row: Fila de inicio para comprobar la colisión.
    * @param block: Bloque que se comprueba si colisiona con otro bloque.
    * @return true si hay colisión con otro bloque, false si no hay colisión.
    */

    private boolean collision(int row, int column, Block block) {
        for (int i = 0; i < block.getRows(); i++) {
            for (int j = 0; j < block.getColumns(); j++) {
                if (block.get(i, j) == 1 && !board[row+i][column+j].isEmpty()) {
                    return true; 
                }
            }
        }

        return false; 
    }

    /**
    * Método que baja el bloque hasta la ultima posicion en la que no hay colision
    * conociendo la columna en que se encuenta el bloque.
    *
    * @param column Columna en la que se intenta colocar el bloque.
    * @param block Bloque que se intenta colocar.
    * @return true si se pudo colocar el bloque, false si no se pudo.
    */

    public boolean drop(int column, Block block) {

        int finalRow = 0; 
        boolean canPlaceBlock = false; 
        boolean collisionDetected = false;
        int i = 0;

        while (i <= this.board.length - block.getRows() && !collisionDetected) {
            if (!collision(i, column, block)) {
                finalRow = i; 
                canPlaceBlock = true;
            } else {
                collisionDetected = true; 
            }
            i++;
        }

        if (canPlaceBlock) {
            logger.info("Se ha desplazado el bloque hacia abajo");  
            placePieceOnBoard(finalRow, column, block);
            return true;
           
        }
        return false;
    }

    /**
     * Método que se encarga de imprimir el tablero.
     * 
     * @return Devuelve la cadena StringBuilder con el contenido del tablero.
     */

    public String toStringBoard(){
        StringBuilder boardString = new StringBuilder();
        
        for (int i = 0; i < board.length; i++) {
            boardString.append('\u2502');
            for (int j = 0; j < this.board[i].length; j++) {
                boardString.append(this.board[i][j].toString()); 
            }

            boardString.append('\u2502');
            boardString.append("\n");
        }
        boardString.append('\u2514');

        for (int i = 0; i < this.board[0].length * 2; i++) {
            boardString.append('\u2500');
        }

        boardString.append('\u2518');
        boardString.append("\n");
        return boardString.toString();
    }


}
