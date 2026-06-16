package com.sudoku.io;

import com.sudoku.model.Command;
import com.sudoku.model.CellLabel;

public class CommandParser {

    public Command parse(String input) {
        String trimmed = input.trim();
        switch (trimmed.toLowerCase()) {
            case "hint" -> {
                return new Command.Hint();
            }
            case "check" -> {
                return new Command.Check();
            }
            case "quit" -> {
                return new Command.Quit();
            }
        }
        String[] inputs = trimmed.split(" ");
        if (inputs.length != 2) {
            throw new IllegalArgumentException("Invalid Command. Format must be e.g. A1 1 or A1 clear.");
        }
        String cellLocation = inputs[0];
        String action = inputs[1];
        if (cellLocation.length() != 2) {
            throw new IllegalArgumentException("Invalid Command. Format must be e.g. A1 1 or A1 clear.");
        }
        char cellRow = Character.toUpperCase(cellLocation.charAt(0));
        char cellCol = cellLocation.charAt(1);
        if (cellRow < 'A' || cellRow > 'I') {
            throw new IllegalArgumentException("Invalid Command. Row must be A-I.");
        }
        if (cellCol < '1' || cellCol > '9') {
            throw new IllegalArgumentException("Invalid Command. Column must be 1-9.");
        }
        int row = CellLabel.rowIndex(cellRow);
        int col = CellLabel.colIndex(cellCol - '0');
        if (action.equalsIgnoreCase("clear")) {
            return new Command.Clear(row, col);
        }
        try {
            int value = Integer.parseInt(action);
            if (value < 1 || value > 9) {
                throw new IllegalArgumentException("Invalid Command. Value must be 1-9.");
            }
            return new Command.Place(row, col, value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid Command. Format must be e.g. A1 1 or A1 clear.");
        }
    }
}
