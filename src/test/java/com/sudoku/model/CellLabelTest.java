package com.sudoku.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CellLabelTest {
    
    @Test
    void rowIndex_shouldMapLetterToIndex() {
        assertEquals(0, CellLabel.rowIndex('A'));
        assertEquals(1, CellLabel.rowIndex('B'));
        assertEquals(2, CellLabel.rowIndex('C'));
        assertEquals(3, CellLabel.rowIndex('D'));
        assertEquals(4, CellLabel.rowIndex('E'));
        assertEquals(5, CellLabel.rowIndex('F'));
        assertEquals(6, CellLabel.rowIndex('G'));
        assertEquals(7, CellLabel.rowIndex('H'));
        assertEquals(8, CellLabel.rowIndex('I'));
    }

    @Test
    void colIndex_shouldMapNumberToIndex() {
        assertEquals(0, CellLabel.colIndex(1));
        assertEquals(1, CellLabel.colIndex(2));
        assertEquals(2, CellLabel.colIndex(3));
        assertEquals(3, CellLabel.colIndex(4));
        assertEquals(4, CellLabel.colIndex(5));
        assertEquals(5, CellLabel.colIndex(6));
        assertEquals(6, CellLabel.colIndex(7));
        assertEquals(7, CellLabel.colIndex(8));
        assertEquals(8, CellLabel.colIndex(9));
    }

}
