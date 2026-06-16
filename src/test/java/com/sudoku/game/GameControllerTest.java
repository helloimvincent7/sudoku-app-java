package com.sudoku.game;

import com.sudoku.io.CommandParser;
import com.sudoku.io.GridPrinter;
import com.sudoku.model.GameResult;
import com.sudoku.model.Grid;
import org.junit.jupiter.api.Test;
import java.io.*;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

public class GameControllerTest {

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(stream));
        action.run();
        System.setOut(original);
        return stream.toString();
    }

    private GameController gameController(String commands, Grid grid) {
        Scanner scanner = new Scanner(commands);
        GridGenerator generator = new GridGenerator();
        Validator validator = new Validator();
        GridPrinter printer = new GridPrinter();
        CommandParser parser = new CommandParser();
        return new GameController(grid, generator, validator, printer, parser, scanner);
    }

    private Grid emptyGrid() {
        return new Grid(new int[9][9], new boolean[9][9]);
    }

    private Grid gridWithPreFilled(int row, int col, int value) {
        int[][] values = new int[9][9];
        boolean[][] preFilled = new boolean[9][9];
        values[row][col] = value;
        preFilled[row][col] = true;
        return new Grid(values, preFilled);
    }

    @Test
    void shouldPrintMoveAcceptedOnValidPlacement() {
        String output = captureOutput(() ->
                gameController("A1 1\nquit", emptyGrid()).run()
        );
        assertTrue(output.contains("Move accepted."));
    }

    @Test
    void shouldPrintErrorForInvalidCommand() {
        String output = captureOutput(() ->
                gameController("invalid\nquit", emptyGrid()).run()
        );
        assertTrue(output.contains("Invalid Command. Format must be e.g. A1 1 or A1 clear."));
    }

    @Test
    void shouldRejectPlaceOnPreFilledCell() {
        Grid grid = gridWithPreFilled(0, 0, 1);
        String output = captureOutput(() ->
                gameController("A1 1\nquit", grid).run()
        );
        assertTrue(output.contains("A1 is pre-filled."));
    }

    @Test
    void shouldRejectClearForPreFilledCell() {
        Grid grid = gridWithPreFilled(0, 0, 1);
        String output = captureOutput(() ->
                gameController("A1 clear\nquit", grid).run()
        );
        assertTrue(output.contains("A1 is pre-filled."));
    }

    @Test
    void shouldRejectClearForEmptyCell() {
        String output = captureOutput(() ->
                gameController("A1 clear\nquit", emptyGrid()).run()
        );
        assertTrue(output.contains("A1 is empty."));
    }

    @Test
    void shouldClearANonPreFilledCell() {
        int[][] values = new int[9][9];
        values[0][0] = 1;
        Grid grid = new Grid(values, new boolean[9][9]);

        String output = captureOutput(() ->
                gameController("A1 clear\nquit", grid).run()
        );
        assertTrue(output.contains("A1 cleared."));
    }

    @Test
    void shouldPrintHintMessage() {
        String output = captureOutput(() ->
                gameController("hint\nquit", emptyGrid()).run()
        );
        assertTrue(output.contains("Hint: Cell"));
    }

    @Test
    void shouldPrintValidationMessageForInvalidGrid() {
        int[][] values = new int[9][9];
        values[0][0] = 1;
        values[0][1] = 1;
        Grid grid = new Grid(values, new boolean[9][9]);

        String output = captureOutput(() ->
                gameController("check\nquit", grid).run()
        );
        assertTrue(output.contains("Number 1 already exists in Row A."));
    }

    @Test
    void shouldReturnQuitWhenUserTypesQuit() {
        GameResult result = gameController("quit", emptyGrid()).run();
        assertEquals(GameResult.QUIT, result);
    }
}