package com.sudoku.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CellTest {

    @Test
    void getValue_shouldReturnValueOfCell() {
        Cell cell = new Cell(1, false);
        assertEquals(1, cell.getValue());
    }

    @Test
    void isPreFilled_shouldReturnTrueIfCellIsPreFilled() {
        Cell cell = new Cell(0, true);
        assertTrue(cell.isPreFilled());
    }

    @Test
    void isPreFilled_shouldReturnFalseIfCellIsNotPreFilled() {
        Cell cell = new Cell(0, false);
        assertFalse(cell.isPreFilled());
    }

    @Test
    void isEmpty_shouldReturnTrueIfValueIsZero() {
        Cell cell = new Cell(0, false);
        assertTrue(cell.isEmpty());
    }

    @Test
    void setValue_shouldUpdateCellWhenPlacingOnNonPreFilledCell() {
        Cell cell = new Cell(1, false);
        cell.setValue(5);
        assertEquals(5, cell.getValue());
    }

    @Test
    void clearValue_shouldClearNonPreFilledCell() {
        Cell cell = new Cell(1, false);
        cell.clearValue();
        assertTrue(cell.isEmpty());
    }
}
