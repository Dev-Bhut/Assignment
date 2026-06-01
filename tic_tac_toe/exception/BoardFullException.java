package com.tss.tic_tac_toe.exception;

public class BoardFullException extends  RuntimeException{

      public BoardFullException() {
        super("Board is full.");
    }
}
