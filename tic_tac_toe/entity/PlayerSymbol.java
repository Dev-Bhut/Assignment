package com.tss.tic_tac_toe.entity;

public enum PlayerSymbol {

    X('X'),
    O('O');

    private final char symbol;

    PlayerSymbol(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public PlayerSymbol nextPlayer() {
        return this == X ? O : X;
    }
}