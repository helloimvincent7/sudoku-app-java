package com.sudoku;

import com.sudoku.game.GameController;
import com.sudoku.game.GridGenerator;
import com.sudoku.game.Validator;
import com.sudoku.io.CommandParser;
import com.sudoku.io.GridPrinter;
import com.sudoku.model.GameResult;
import com.sudoku.model.Grid;

import java.util.Scanner;

public class SudokuApp {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            GameResult result;

            do {
                GridGenerator generator = new GridGenerator();
                Grid grid = generator.generateGrid();
                Validator validator = new Validator();
                GridPrinter printer = new GridPrinter();
                CommandParser parser = new CommandParser();

                GameController controller = new GameController(
                        grid, generator, validator, printer, parser, scanner
                );

                result = controller.run();

                if (result == GameResult.WIN) {
                    System.out.println("Press any key to play again...");
                    scanner.nextLine();
                }

            } while (result != GameResult.QUIT);

            System.out.println("Thanks for playing!");
        }
    }
}
