package com.sudoku.game;

import com.sudoku.model.Grid;
import com.sudoku.model.CellLabel;

import java.util.HashSet;
import java.util.Set;

public class Validator {

    public void validate(Grid grid) {
        validateRows(grid);
        validateColumns(grid);
        validateSubGrids(grid);
    }

    private void validateRows(Grid grid) {
        for (int row = 0; row < 9; row++) {
            int[] currentRow = new int[9];
            for (int col = 0; col < 9; col++) {
                currentRow[col] = grid.getCell(row, col).getValue();
            }
            int duplicate = checkForDuplicates(currentRow);
            if (duplicate != -1) {
                throw new IllegalStateException("Number " + duplicate + " already exists in Row " + CellLabel.rowLabel(row) + ".");
            }
        }
    }

    private void validateColumns(Grid grid) {
        for (int col = 0; col < 9; col++) {
            int[] currentColumn = new int[9];
            for (int row = 0; row < 9; row++) {
                currentColumn[row] = grid.getCell(row, col).getValue();
            }
            int duplicate = checkForDuplicates(currentColumn);
            if (duplicate != -1) {
                throw new IllegalStateException("Number " + duplicate + " already exists in Column " + CellLabel.colLabel(col) + ".");
            }
        }
    }

    private void validateSubGrids(Grid grid) {
        for (int subGridRow = 0; subGridRow < 3; subGridRow++) {
            for (int subGridCol = 0; subGridCol < 3; subGridCol++) {
                int[] currentSubGrid = new int[9];
                int index = 0;
                for (int row = 0; row < 3; row++) {
                    for (int col = 0; col < 3; col++) {
                        currentSubGrid[index++] = grid.getCell(subGridRow * 3 + row, subGridCol * 3 + col).getValue();
                    }
                }
                int duplicate = checkForDuplicates(currentSubGrid);
                if (duplicate != -1) {
                    throw new IllegalStateException("Number " + duplicate + " already exists in the same 3x3 subgrid.");
                }
            }
        }
    }

    private int checkForDuplicates(int[] toCheck) {
        Set<Integer> seen = new HashSet<>();
        for (int value : toCheck) {
            if (value != 0 && !seen.add(value)) {
                return value;
            }
        }
        return -1;
    }
}
