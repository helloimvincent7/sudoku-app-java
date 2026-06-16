package com.sudoku.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GridTest {

    private Grid emptyGrid() {
        return new Grid(new int[9][9], new boolean[9][9]);
    }

    private Grid gridWithValue(int row, int col, int value) {
        int[][] values = new int[9][9];
        values[row][col] = value;
        return new Grid(values, new boolean[9][9]);
    }

    private Grid fullGrid() {
        int[][] values = new int[9][9];
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                values[row][col] = 1;
            }
        }
        return new Grid(values, new boolean[9][9]);
    }

    @Test
    void getCell_shouldReturnCorrectCell() {
        Grid grid = gridWithValue(0, 0, 1);
        Cell cell = grid.getCell(0, 0);
        assertEquals(1, cell.getValue());
    }

    @Test
    void isFilled_shouldReturnFalseWhenThereAreEmptyCells() {
        assertFalse(emptyGrid().isFilled());
    }

    @Test
    void isFilled_shouldReturnTrueWhenAllCellHaveValues() {
        assertTrue(fullGrid().isFilled());
    }

}
