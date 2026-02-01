package es.unileon.prg1.tetris;

public class ArrayNxN extends ArrayMxN{

    public ArrayNxN(int size) {
        super(size,size);
    }

    public ArrayNxN(ArrayMxN initial) {
        this(Math.max(initial.rows(), initial.columns()));
        // complete the rest of the code
        for (int i = 0; i < Math.min(this.rows(), initial.rows()); i++) {
            for (int j = 0; j < Math.min(this.columns(), initial.columns()); j++) {
               this.set(i, j, initial.get(i, j));
            }
        }
    }

    private int length() {
        return this.array.length;
    }

    private boolean isEmptyRow(int m) {
        for(int i = 0 ; i < this.length(); i++){
            if(this.get(m, i) != 0){
                return false;
            }
        }
        return true;
    }

    private boolean isEmptyColumn(int n) {
         for(int i = 0 ; i < this.length(); i++){
            if(this.get(i, n) != 0){
                return false;
            }
        }
        return true;
    }

    private int getEmptyColumnsLeft() {
        int count = 0;
        boolean isEmptyColumn = true;
        for(int i = 0; i < this.length(); i++){
            if(this.isEmptyColumn(i) && isEmptyColumn){
                count++;
            }else{
                isEmptyColumn = false;
            }
         }
         return count;
    }   

    private int getEmptyColumnsRight() {
        int count = 0;
        boolean isEmptyColumn = true;
        for(int i = this.length()-1; i >= 0; i--){
            if(this.isEmptyColumn(i) && isEmptyColumn){
                count++;
            }else{
                isEmptyColumn = false;
            }
         }
         return count;
    }

    private int getEmptyRowsDown() {
        int count = 0;
        boolean isEmptyRow = true;
        for(int i = this.length()-1; i >= 0; i--){
            if(this.isEmptyRow(i) && isEmptyRow){
                count++;
            }else{
                isEmptyRow = false;
            }
         }
         return count;
    }

    private int getEmptyRowsUp() {
        int count = 0;
         boolean isEmptyRow = true;
        for(int i = 0; i < this.length(); i++){
            if(this.isEmptyRow(i) && isEmptyRow){
                count++;
            }else{
                 isEmptyRow = false;
            }
         }
         return count;
    }

    public ArrayMxN getMinArray() {

        if (this.getEmptyRowsUp() * this.getEmptyColumnsLeft() == this.rows() * this.columns()) {
            return null;
        }
    
        int noEmptyRow = this.rows() - getEmptyRowsUp() - getEmptyRowsDown();
        int noEmptyColumn = this.columns() - getEmptyColumnsLeft() - getEmptyColumnsRight();
        int size = noEmptyRow * noEmptyColumn;
        int aux[] = new int[size];
        int count = 0;
        ArrayMxN resultado = new ArrayMxN(noEmptyRow, noEmptyColumn);
    
        for (int i = 0; i < this.rows(); i++) {
            for (int j = 0; j < this.columns(); j++) {
                if (!this.isEmptyRow(i) && !this.isEmptyColumn(j)) {
                    aux[count] = this.get(i, j);
                    count++;
                }
            }
        }
    
        count = 0;
    
        for (int i = 0; i < noEmptyRow; i++) {
            for (int j = 0; j < noEmptyColumn; j++) {
                resultado.set(i, j, aux[count]);
                count++;
            }
        }
    
        return resultado;
    }

    public int get(int row, int column) {
        if(row >= 0 && row < this.length() && column >= 0 && column < this.length()){
            return array[row][column];
        }else{
            return Integer.MIN_VALUE;
        }
    }

    public boolean set(int row, int column, int value) {
        if(row >= 0 && row <this.length() && column >= 0 && column < this.length()){
            array[row][column] = value;
            return true;
       }else{
            return false;
       }
    }

    public ArrayNxN getIdentity() {
        ArrayNxN identity = new ArrayNxN(this.length());
        for(int i = 0; i <this.length();i++){
            identity.set(i, i, 1);
        }

        return identity;

    }

    public ArrayNxN mirrorV() {

        ArrayNxN vertical = new ArrayNxN(this.length());
        int size = this.length()*this.length();
        int aux[] = new int[size];
        int count = 0;

        for(int i = 0; i < this.length();i++){
            for(int j = 0; j <this.length();j++){
                aux[count] = this.get(i,j);
                count++;
            }
        }

        count = 0;

        for(int i = 0; i < this.length();i++){
            for(int j = this.length()-1; j >= 0; j--){
                vertical.set(i, j, aux[count]);
                count++;
            }
        }

        return vertical;
    }

    public ArrayNxN mirrorH() {

        ArrayNxN horizontal = new ArrayNxN(this.length());
        int size = this.length()*this.length();
        int aux[] = new int[size];
        int count = 0;

        for(int i = 0; i < this.length();i++){
            for(int j = 0; j <this.length();j++){
                aux[count] = this.get(i,j);
                count++;
            }
        }

        count = 0;

        for(int i = this.length()-1; i >= 0; i--){
            for(int j = 0; j < this.length(); j++){
                horizontal.set(i, j, aux[count]);
                count++;
            }
        }

        return horizontal;
    }

    public ArrayNxN transpose() {

        ArrayNxN transpose = new ArrayNxN(this.length());
        for(int i = 0; i < this.length(); i++){
            for(int j = 0; j < this.length(); j++){
                transpose.set(i, j, this.get(j, i));
            }
        }

        return transpose;
    }

    public ArrayNxN multiply(ArrayNxN another) {

        if(this.length() != another.length()){
            return null;
        }

        ArrayNxN multiply = new ArrayNxN(this.length());
        int num = 0;
        for(int i = 0; i <this.length(); i++){
            for(int j = 0; j <this.length(); j++){
                num = 0;
                for(int k = 0; k<this.length();k++){
                    num += this.get(i,k)*another.get(k, j);
                    multiply.set(i, j, num);
                }
            }
        }

        return multiply;
    }

    public ArrayNxN spinRight() {
        ArrayNxN spinnedArray;
        spinnedArray = this.transpose().multiply(this.getIdentity().mirrorV());
        return spinnedArray;
    }

    public ArrayNxN spinLeft() {
        ArrayNxN spinnedArray;
        spinnedArray = this.transpose().multiply(this.getIdentity()).mirrorH();
        return spinnedArray;
    }

    public String toString() {
        StringBuilder arrayString = new StringBuilder();
        for(int i = 0; i < this.length();i++){
            for(int j = 0; j < this.length();j++){
                arrayString.append(this.get(i, j));
            }
            arrayString.append("\n");
        }
        return arrayString.toString();
    }
}