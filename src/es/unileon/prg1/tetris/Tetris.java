package es.unileon.prg1.tetris;

import es.unileon.prg1.tetris.strategy.ColorStrategySingleton;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Random;

/**
 * La clase Tetris, compuesta por un board y un block se encarga de la lógica
 * del juego para su correcto funcionamiento.
 * 
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García
 
 */

public class Tetris {

    /**
     * Se declaran las variables en privado.
     */

    private int rows;
    private int columns;
    private final Board board;
    private int score ;
    private Block block;
    private int coord;
    private Random randomNumber;
    private static final Logger logger = LogManager.getLogger(Tetris.class);

    /**
     * Se crea el constructor de Tetris, que se encarga de crear el tablero board
     * con un tamaño
     * de entre 5-20 filas y entre 6-20 columnas, tambien se selecciona el modo de
     * juego a color o ASCII.
     *
     * 
     * @param rows          Número de filas del tablero.
     * @param columns       Número de columnas del tablero.
     * @param color         Inicializa el juego en modo Color o modo ASCII.
     * @throws TetrisException Salta si el valor introducido no esta entre el rango
     *                         permitido de las filas y las columnas.
     */

    public Tetris(int rows, int columns, String color) throws TetrisException {
        if (rows < 5 || rows > 20) {
            throw new TetrisException("Error, el numero mínimo de filas es 5 y el máximo es 20.");
        }
        if (columns < 6 || columns > 20) {
            throw new TetrisException("Error, el numero mínimo de columnas es 6 y el numero máximo es 20.");
        }
        ColorStrategySingleton.getInstance(color);
        this.rows = rows;
        this.columns = columns;
        this.score = 0;
        this.board = new Board(rows, columns);
        this.coord = 0;
        this.randomNumber = new Random();
        this.randomNumber.setSeed(System.currentTimeMillis());
        set(create(randomNumber.nextInt(7) + 1));
    }

    /**
     * Método encargado de crear el bloque en función de
     * uno de los 7 tipos que hay (O, I, J, L, S, T, Z).
     *
     * @param blockType: 1) BloqueO; 2) BloqueI; 3) BloqueJ; 4) BloqueL; 5) BloqueT;
     *                   6) BloqueS; 7) BloqueZ.
     * 
     * @return devuelve de que tipo es el nuevo bloque.
     */

    public Block create(int blockType) {
        Block block = new Block();
        switch (blockType) {
            case 1:
                block = new Block();
                logger.info("Bloque 0 creado.");
                break;
            case 2:
                block = new BlockI();
                logger.info("Bloque I creado.");
                break;
            case 3:
                block = new BlockJ();
                logger.info("Bloque J creado.");
                break;
            case 4:
                block = new BlockL();
                logger.info("Bloque L creado.");
                break;
            case 5:
                block = new BlockT();
                logger.info("Bloque T creado.");
                break;
            case 6:
                block = new BlockS();
                logger.info("Bloque S creado.");
                break;
            case 7:
                block = new BlockZ();
                logger.info("Bloque T creado.");
                break;
        }
        return block;
    }

    /**
     * Método que crea el bloque block con
     * el que jugaremos.
     *
     * @param blockPlayed Bloque con el que se juega.
     */

    public void set(Block blockPlayed) {
        block = blockPlayed;
        logger.info("Bloque actual de juego instanciado");
    }

    /**
     * Método que desplaza el bloque hacia la izquierda
     * restando posiciones a la coordenada.
     *
     * @throws TetrisException Si la pieza se sale del tablero por la izquierda.
     */

    public void moveLeft() throws TetrisException {
        if(this.coord <= 0) {
            logger.info("Se ha intentado desplazar el bloque a la izquierda pero no se puede");
            System.out.println("Cannot move further to the left.");
            throw new TetrisException("No se puede mover el bloque más hacia la izquierda.");
        }
        else{
             this.coord--;
             logger.info("Se ha desplazado el bloque a la izquierda");
        }
        
    }

    /**
     * Método que desplaza el bloque hacia la derecha
     * sumando posiciones a la coordenada.
     *
     * @throws TetrisException Si la pieza se sale del tablero por la derecha.
     */

    public void moveRight() throws TetrisException{
        if(this.coord +1 + this.block.block.array[0].length > this.columns) {
            logger.info("Se ha intentado desplazar el bloque a la derecha pero no se puede");
            System.out.println("Cannot move further to the right");
            throw new TetrisException("No se puede mover el bloque más hacia la derecha.");
        }else{
             this.coord++;
             logger.info("Se ha desplazado el bloque a la derecha");
        }
    }

    /**
     * Método que incrementa el valor de la puntuación cada
     * vez que el jugador complete una fila.
     * 
     * @return devuelve la puntuación del jugador.
     */

    public int getPoints() {
        return this.score;
    }

    /**
     * Método para girar el bloque hacia la izquierda.
     *
     * @see Block#spinLeft(int, int)  Se utilizan el método spinLeft de la clase Block.
     */

    public void spinLeft() {
        this.coord = this.block.spinLeft(this.coord, this.columns);
        logger.info("Se gira el bloque hacia la izquierda");
    }

    /**
     * Método para girar el bloque hacia la derecha.
     *
     * @see Block#spinRight(int, int)  Se utilizan el método spinRight de la clase Block.
     */

    public void spinRight() {
        this.coord = this.block.spinRight(this.coord, this.columns);;
    }

    /**
     * Método para bajar la pieza hacia el tablero. Se incrementan los puntos en caso de que una
     * fila esté completa, se establece la coordenada del bloque a 0 y se genera una nueva pieza
     * para poder seguir jugando.
     *
     * @see Board#drop(int, Block)  Se implementa el método drop de la clase Board.
     * @see Board#clearFullRows() Se utiliza para comprobar las filas llenas y así poder incrementar el puntaje.
     *
     * @return devuelve el valor true o false del método drop de Board.
     */

    public boolean drop() {
        boolean dropStatus = board.drop(this.coord, block);
        if (dropStatus) {
            int clearedRowsPoints = board.clearFullRows();
            this.score += clearedRowsPoints;
            logger.info("Se suman " + clearedRowsPoints + " puntos.");
            coord = 0;
            set(create(randomNumber.nextInt(7) + 1));
        }
        return dropStatus;
    }

    /**
     * Método encargado de imprimir el tablero y la puntuación del jugador.
     *
     * @see Board#toStringBoard()  Se utiliza el método toStringBoard de la clase Board.
     * @see Block#toStringBlock(int)  Se implementa el método toStringBlock de la clase Block.
     * 
     * @return Devuelve la suma de los toString de otras clases para imprimir el tablero de juego completo.
     */

     public String toString() {
         return block.toStringBlock(this.coord) + "\n" + board.toStringBoard() + "POINTS: " + getPoints();
    }
    
}
