package com.sudoku.model;

public class CellLabel {
    public static char rowLabel(int index)       { return (char) ('A' + index); }
    public static int  colLabel(int index)       { return index + 1; }
    public static String of(int row, int col)    { return rowLabel(row) + "" + colLabel(col); }

    public static int rowIndex(char letter)      { return Character.toUpperCase(letter) - 'A'; }
    public static int colIndex(int number)       { return number - 1; }
}
