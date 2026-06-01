package com.tss.tic_tac_toe.entity;

public class Board {

    private final Cell[][] cells;

    public Board() {
        cells = new Cell[3][3];
           int position = 1;
           for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                cells[row][col] = new Cell(position++);
            }
        }
    }

    public Cell[][] getCells() {
        return cells;
    }

    public boolean isBoardFull() {
        for (int row = 0; row < cells.length; row++) {
            for (int col = 0; col < cells[row].length; col++) {
                if (cells[row][col].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }


    }
