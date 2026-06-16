package com.sudoku.io;

import com.sudoku.model.Grid;
import com.sudoku.model.CellLabel;

public class GridPrinter {

    public void print(Grid grid) {
        System.out.println("  1 2 3 4 5 6 7 8 9");
        for (int row = 0; row < 9; row++) {
            System.out.print(CellLabel.rowLabel(row) + " ");
            for (int col = 0; col < 9; col++) {
                int value = grid.getCell(row,col).getValue();
                System.out.print(value != 0 ? value + " " : "_ ");
            }
            System.out.println();
        }
    }
}
