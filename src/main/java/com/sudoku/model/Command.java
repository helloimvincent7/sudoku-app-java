package com.sudoku.model;

public abstract sealed class Command permits
Command.Place, Command.Clear, Command.Hint, Command.Check, Command.Quit {

    public static final class Place extends Command {
        public final int row, col, value;
        public Place(int row, int col, int value) {
            this.row = row;
            this.col = col;
            this.value = value;
        }
    }

    public static final class Clear extends Command {
        public final int row, col;
        public Clear(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public static final class Hint extends Command {}
    public static final class Check extends Command {}
    public static final class Quit extends Command {}
}
