package com.sudoku.game;

import com.sudoku.io.CommandParser;
import com.sudoku.io.GridPrinter;
import com.sudoku.model.Cell;
import com.sudoku.model.Command;
import com.sudoku.model.GameResult;
import com.sudoku.model.Grid;
import com.sudoku.model.CellLabel;

import java.util.Scanner;

public class GameController {

    private final Grid grid;
    private final GridGenerator generator;
    private final Validator validator;
    private final GridPrinter printer;
    private final CommandParser parser;
    private final Scanner scanner;

    public GameController(
            Grid grid,
            GridGenerator generator,
            Validator validator,
            GridPrinter printer,
            CommandParser parser,
            Scanner scanner
    ) {
        this.grid = grid;
        this.generator = generator;
        this.validator = validator;
        this.printer = printer;
        this.parser = parser;
        this.scanner = scanner;
    }

    public GameResult run() {
        System.out.println("Welcome to Sudoku!\n");
        System.out.println("Here is your puzzle:");

        printer.print(grid);
        String instruction = "\nEnter command (e.g., A3 4, C5 clear, hint, check, quit): ";
        System.out.println(instruction);

        while (scanner.hasNextLine()) {
            String input = scanner.nextLine();

            try {
                Command command = parser.parse(input);
                GameResult result = handleCommand(command);
                if (result != null) return result;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                printCurrentGrid();
            }

            System.out.println(instruction);
        }
        return GameResult.QUIT;
    }

    private GameResult handleCommand(Command command) {
        switch (command) {
            case Command.Place place -> {
                return handlePlace(place);
            }
            case Command.Clear clear -> handleClear(clear);
            case Command.Hint hint -> {
                return handleHint();
            }
            case Command.Check check -> handleCheck();
            case Command.Quit quit -> {
                return GameResult.QUIT;
            }
        }
        return null;
    }

    private GameResult handlePlace(Command.Place command) {
        Cell cell = grid.getCell(command.row, command.col);
        if (cell.isPreFilled()) {
            System.out.println("Invalid Move. " + CellLabel.of(command.row, command.col) + " is pre-filled.");
            printCurrentGrid();
            return null;
        }
        cell.setValue(command.value);
        System.out.println("Move accepted.");
        printCurrentGrid();
        return checkForWin();
    }

    private void handleClear(Command.Clear command) {
        Cell cell = grid.getCell(command.row, command.col);
        String cellLabel = CellLabel.of(command.row, command.col);
        if (cell.isPreFilled()) {
            System.out.println("Invalid Move. " + cellLabel + " is pre-filled.");
        } else if (cell.isEmpty()) {
            System.out.println("Invalid Move. " + cellLabel + " is empty.");
        }
        else {
            cell.clearValue();
            System.out.println(cellLabel + " cleared.");
        }
        printCurrentGrid();
    }

    private void handleCheck() {
        try {
            validator.validate(grid);
            System.out.println("No rule violations detected.");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private GameResult handleHint() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid.getCell(row, col).isEmpty()) {
                    int hintValue = generator.getHintValue(row, col);
                    grid.getCell(row, col).setValue(hintValue);
                    System.out.println("Hint: Cell " + CellLabel.of(row, col) + " = " + hintValue);
                    return checkForWin();
                }
            }
        }
        System.out.println("No empty cells remaining.");
        return null;
    }

    private GameResult checkForWin() {
        if (grid.isFilled()) {
            try {
                validator.validate(grid);
                System.out.println("\nYou have successfully completed the Sudoku puzzle!");
                return GameResult.WIN;
            } catch (IllegalStateException e) {
                return null;
            }
        }
        return null;
    }

    private void printCurrentGrid() {
        System.out.println("\nCurrent grid:");
        printer.print(grid);
    }
}