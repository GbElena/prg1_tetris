package es.unileon.prg1.tetris;

public class ArrayMxN {
    protected int[][] array;

    public ArrayMxN(int rows, int columns){
        array = new int[rows][columns];
    }

    public int rows(){
        return array.length;
    }

    public int columns(){
        return array[0].length;
    }

    public int get(int row, int column) {
        if(row >= 0 && row < this.rows() && column >= 0 && column < this.columns()){
            return array[row][column];
        }else{
            return Integer.MIN_VALUE;
        }
    }

    public boolean set(int row, int column, int value) {
        if(row >= 0 && row < this.rows() && column >= 0 && column <this.columns()){
            this.array[row][column] = value;
            return true;
        }else{
           return false;
        }
    }

    public String toString(){
        StringBuilder arrayString = new StringBuilder();
        for(int i = 0; i < this.rows();i++){
            for(int j = 0; j < this.columns();j++){
                arrayString.append(this.get(i, j));
            }
            arrayString.append("\n");
        }
        return arrayString.toString();
    }
}
