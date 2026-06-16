package com.sudoku.game;

import com.sudoku.model.Grid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GridGenerator {

    private final int[][] solutionGrid;
    private final Grid grid;

    public GridGenerator() {
        int[][] grid = new int[9][9];
        solveGrid(grid);

        solutionGrid = copyGrid(grid);

        int[][] values = copyGrid(grid);
        removeCells(values);

        boolean[][] isPreFilled = new boolean[9][9];
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                isPreFilled[row][col] = values[row][col] != 0;
            }
        }

        this.grid = new Grid(values, isPreFilled);

    }

    public Grid generateGrid() {
        return grid;
    }

    private boolean solveGrid(int[][] grid) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid[row][col] == 0) {
                    List<Integer> numbers = getShuffledNumbers();
                    for (int num : numbers) {
                        if (isValidPlacement(grid, row, col, num)) {
                            grid[row][col] = num;
                            if (solveGrid(grid)) {
                                return true;
                            }
                            grid[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValidPlacement(int[][] grid, int row, int col, int num) {
        for (int c = 0; c < 9; c++) {
            if (grid[row][c] == num) {
                return false;
            }
        }

        for (int r = 0; r < 9; r++) {
            if (grid[r][col] == num) {
                return false;
            }
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if (grid[r][c] == num) return false;
            }
        }

        return true;
    }

    private void removeCells(int[][] grid) {
        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < 81; i++) {
            positions.add(i);
        }
        Collections.shuffle(positions);

        for (int i = 0; i < 51; i++) {
            int pos = positions.get(i);
            grid[pos / 9][pos % 9] = 0;
        }
    }

    private List<Integer> getShuffledNumbers() {
        List<Integer> shuffledNumbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)
        );
        Collections.shuffle(shuffledNumbers);
        return shuffledNumbers;
    }

    private int[][] copyGrid(int[][] grid) {
        int[][] copy = new int[9][9];
        for (int row = 0; row < 9; row++) {
            copy[row] = grid[row].clone();
        }
        return copy;
    }

    public int getHintValue(int row, int col) {
        return solutionGrid[row][col];
    }
}
