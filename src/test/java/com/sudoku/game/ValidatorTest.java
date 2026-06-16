package com.sudoku.game;

import com.sudoku.model.Grid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidatorTest {

    private final Validator validator = new Validator();

    private Grid emptyGrid() {
        return new Grid(new int[9][9], new boolean[9][9]);
    }

    @Test
    void shouldNotThrowErrorForValidGrid() {
        assertDoesNotThrow(() -> validator.validate(emptyGrid()));
    }

    @Test
    void shouldThrowErrorWhenRowHasDuplicate() {
        int[][] values = new int[9][9];
        values[0][0] = 1;
        values[0][8] = 1;
        Grid grid = new Grid(values, new boolean[9][9]);
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> validator.validate(grid));
        assertEquals("Number 1 already exists in Row A.", e.getMessage());
    }

    @Test
    void shouldThrowErrorWhenColumnHasDuplicate() {
        int[][] values = new int[9][9];
        values[0][0] = 2;
        values[8][0] = 2;
        Grid grid = new Grid(values, new boolean[9][9]);
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> validator.validate(grid));
        assertEquals("Number 2 already exists in Column 1.", e.getMessage());
    }

    @Test
    void shouldThrowErrorWhenSubGridHasDuplicate() {
        int[][] values = new int[9][9];
        values[0][0] = 3;
        values[1][1] = 3;
        Grid grid = new Grid(values, new boolean[9][9]);
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> validator.validate(grid));
        assertEquals("Number 3 already exists in the same 3x3 subgrid.", e.getMessage());
    }
}
