package com.sudoku.model;

public class Cell {
    private int value;
    private final boolean isPreFilled;

    public Cell(int value, boolean isPreFilled) {
        this.value = value;
        this.isPreFilled = isPreFilled;
    }

    public int getValue() {
        return value;
    }

    public boolean isPreFilled() {
        return isPreFilled;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public boolean isEmpty() {
        return value == 0;
    }

    public void clearValue() {
        this.value = 0;
    }
}
