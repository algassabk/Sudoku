package com.sudoku.model;

public class SudokuCell {
    private int value;
    private final boolean fixed;

    public SudokuCell(int value, boolean fixed) {
        this.value = value;
        this.fixed = fixed;
    }

    public int getValue() {
        return value;
    }

    public boolean isFixed() {
        return fixed;
    }

    public void setValue(int value) {
        if (fixed) throw new IllegalStateException("Cannot modify a fixed cell.");
        this.value = value;
    }


    public void forceSetValue(int value) {
        this.value = value;
    }
}
