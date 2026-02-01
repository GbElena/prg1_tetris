package es.unileon.prg1.tetris;

public class MainTetris {
    public static void main(String args[]) {
        Tetris tetris;
        TetrisTextUI ui;

        if (args.length != 3) {
            System.out.println("3 argumentos esperados: " + args[0] + "," + args[1] + " y " + args[2]);
        } else {
            try {
                int rows = Integer.parseInt(args[0]);
                int columns = Integer.parseInt(args[1]);
                String color = args[2];
                tetris = new Tetris(rows, columns, color);
                ui = new TetrisTextUI(tetris);
                ui.init();
            } catch (TetrisException e) {
                System.out.println(e.getMessage());
            }
        }

    }
}