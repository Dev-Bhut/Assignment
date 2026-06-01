package com.tss.tic_tac_toe.entity;

public class Cell {

    private final int position;
    private char value;

    public Cell(int position) {
        this.position = position;
        this.value = ' ';
    }

    public int getPosition() {
        return position;
    }

    public char getValue() {
        return value;
    }

    public void setValue(char value) {
        this.value = value;
    }

    public boolean isEmpty() {
        return value == ' ';
    }

    public String displayValue() {

        if (isEmpty()) {
            return String.valueOf(position);
        }

        return String.valueOf(value);
    }
}