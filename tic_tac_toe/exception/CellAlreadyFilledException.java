package com.tss.tic_tac_toe.exception;

public class CellAlreadyFilledException extends RuntimeException {

    public CellAlreadyFilledException() {
        super("Cell already filled.");
    }
}