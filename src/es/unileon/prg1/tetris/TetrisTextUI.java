package es.unileon.prg1.tetris;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * La clase TetrisTextUI se encarga de dibujar la interfaz de usuario y de asignar los controles
 * con los que el usuario podrá interactuar por teclado con el juego.
 *
 * @version 1.0
 * @author GRUPO 6N Jimena Onrubia   Elena García
 */

public class TetrisTextUI {

    /**
     * Se declara la variable en privado.
     */

    private Tetris tetris;
    private static final Logger logger = LogManager.getLogger(TetrisTextUI.class);


    /**
     * Se crea el constructor de la clase TetrisTextUI, donde se crea
     * la interfaz de usuario.
     *
     * @param tetris Se le pasa una instancia de la clase tetris como parámetro.
     */

    public TetrisTextUI(Tetris tetris) {
        this.tetris = tetris;
    }

    /**
     * Método que se encarga de ejecutar el juego e imprime el tablero y el bloque de juego.
     */

    public void init() {
        logger.info("Juego iniciado.");
        System.out.println("-Welcome to Tetris.-\n");
        String input = "";
        do {
            System.out.println("\n\u001b[43;1m T \u001b[42;1m E \u001b[46m T \u001b[44m R \u001b[41;1m I \u001b[45;1m S \u001B[0m\n");
            System.out.println(tetris.toString());
            System.out.println("\n'W' -> spin left 'E' -> spin right " +
                    "'A' -> move left 'S' -> drop 'D' -> move right" +
                    "\n\"Exit\" to leave tetris.");
            try{
                input = getUserInput();
            } catch (TetrisException e) {
                e.getMessage();
            }

        } while (!input.equalsIgnoreCase("EXIT"));
    }

    /**
     * Método que se encarga de recibir la entrada por teclado del usuario.
     *
     * @see Tetris Se utilizan los métodos de la clase Tetris W) spinLeft, E) spinRight, A) moveLeft, D) moveRight, S) drop.
     * 
     * @return Devuelve la entrada de texto del usuario.
     */

    public String getUserInput() throws TetrisException{
        String input = null;
        boolean incorrectInput = true;
        while(incorrectInput) {
            input = Keyboard.readString().toUpperCase();
            switch(input) {
                case "W":
                    tetris.spinLeft();
                    incorrectInput = false;
                    break;
                case "E":
                    tetris.spinRight();
                    incorrectInput = false;
                    break;
                case "A":
                    tetris.moveLeft();
                    incorrectInput = false;
                    break;
                case "S":
                    if(!tetris.drop()) {
                        input = "EXIT";
                        System.out.println("Has perdido.");
                    }
                    incorrectInput = false;
                    break;
                case "D":
                    tetris.moveRight();
                    incorrectInput = false;
                    break;
                case "EXIT":
                    incorrectInput = false;
                    logger.info("El usuario ha decidido salir del juego");
                    break;
                default:
                    System.out.println("No se introdujo un carácter válido, vuelva a intentarlo.");
            }
        }
        return input;
    }

}
