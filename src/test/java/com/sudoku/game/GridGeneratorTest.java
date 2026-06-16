package com.sudoku.game;

import com.sudoku.model.Grid;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GridGeneratorTest {

    private final GridGenerator generator = new GridGenerator();

    @Test
    void generatedGridShouldBeAValidSudoku() {
        Grid grid = generator.generateGrid();
        Validator validator = new Validator();
        assertDoesNotThrow(() -> validator.validate(grid));
    }

    @Test
    void generatedGridShouldHave30PreFilledCells() {
        Grid grid = generator.generateGrid();
        int preFilledCount = 0;
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid.getCell(row,col).isPreFilled()) {
                    preFilledCount++;
                }
            }
        }
        assertEquals(30, preFilledCount);
    }

}