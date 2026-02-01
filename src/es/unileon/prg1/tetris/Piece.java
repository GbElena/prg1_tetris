package es.unileon.prg1.tetris;

import es.unileon.prg1.tetris.strategy.ColorStrategySingleton;

public class Piece {

   private Color color;
    private String sign;
    private final int points;

    public Piece() {
        this.color = Color.NONE;
        this.sign = "  ";
        this.points = 0;
    }

    public Piece(Color color, String sign, int points) {
        this.color = color;
        this.sign = sign + " ";
        this.points = points;
    }

    public Piece(Piece another, int points) {
        this.color = another.getColor();
        this.sign = another.getSign();
        this.points = another.getPoints();
    }


    public Color getColor() {
        return this.color;
    }

    public String getSign() {
        return this.sign;
    }

    public int getPoints() {
        return this.points;
    }

    public boolean isEmpty() {
        return this.sign.trim().length() == 0;
    }

    public String toString() {
        return ColorStrategySingleton.getInstance().toString(this);
    }

}
