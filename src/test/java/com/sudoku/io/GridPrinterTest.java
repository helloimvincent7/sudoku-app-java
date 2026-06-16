package com.sudoku.io;

import com.sudoku.model.Grid;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class GridPrinterTest {

    private final GridPrinter printer = new GridPrinter();

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(stream));
        action.run();
        System.setOut(original);
        return stream.toString();
    }

    @Test
    void shouldPrintColumnHeader() {
        Grid grid = new Grid(new int[9][9], new boolean[9][9]);
        String output = captureOutput(() -> printer.print(grid));
        assertTrue(output.contains("1 2 3 4 5 6 7 8 9"));
    }

    @Test
    void shouldPrintRowHeader() {
        Grid grid = new Grid(new int[9][9], new boolean[9][9]);
        String output = captureOutput(() -> printer.print(grid));
        assertTrue(output.contains("A"));
    }

    @Test
    void shouldPrintUnderlineForEmptyCells() {
        Grid grid = new Grid(new int[9][9], new boolean[9][9]);
        String output = captureOutput(() -> printer.print(grid));
        assertTrue(output.contains("_"));
    }

    @Test
    void shouldPrintValueOfCell() {
        int[][] values = new int[9][9];
        values[0][0] = 1;
        Grid grid = new Grid(values, new boolean[9][9]);
        String output = captureOutput(() -> printer.print(grid));
        assertTrue(output.contains("1"));
    }
}