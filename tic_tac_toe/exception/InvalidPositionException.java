package com.tss.tic_tac_toe.exception;


    public class InvalidPositionException extends RuntimeException {

             public InvalidPositionException() {
                 super("Position must be between 1 and 9.");
        }
}
