package com.tss.tic_tac_toe.service;

import com.tss.tic_tac_toe.entity.Board;
import com.tss.tic_tac_toe.entity.Cell;
import com.tss.tic_tac_toe.entity.PlayerSymbol;
import com.tss.tic_tac_toe.exception.BoardFullException;
import com.tss.tic_tac_toe.exception.CellAlreadyFilledException;
import com.tss.tic_tac_toe.exception.InvalidPositionException;
import com.tss.tic_tac_toe.service.GameService;

public class GameService {

    public void makeMove(Board board, int position, PlayerSymbol player) {

        if (board.isBoardFull()) {
            throw new BoardFullException();
        }

        if (position < 1 || position > 9) {
            throw new InvalidPositionException();
        }

        int row = (position - 1) / 3;
        int col = (position - 1) % 3;

        Cell cell = board.getCells()[row][col];

        if (!cell.isEmpty()) {
            throw new CellAlreadyFilledException();
        }

        cell.setValue(player.getSymbol());
    }

    public boolean hasWon(Board board, PlayerSymbol player) {

        char symbol = player.getSymbol();

        Cell[][] cells = board.getCells();

        for (int row = 0; row < 3; row++) {

            if (cells[row][0].getValue() == symbol
                    && cells[row][1].getValue() == symbol
                    && cells[row][2].getValue() == symbol) {

                return true;
            }
        }

        for (int col = 0; col < 3; col++) {

            if (cells[0][col].getValue() == symbol
                    && cells[1][col].getValue() == symbol
                    && cells[2][col].getValue() == symbol) {

                return true;
            }
        }

        if (cells[0][0].getValue() == symbol
                && cells[1][1].getValue() == symbol
                && cells[2][2].getValue() == symbol) {

            return true;
        }

        if (cells[0][2].getValue() == symbol
                && cells[1][1].getValue() == symbol
                && cells[2][0].getValue() == symbol) {

            return true;
        }

        return false;
    }

    public void printBoard(Board board) {

        Cell[][] cells = board.getCells();

        System.out.println();

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                System.out.print(cells[row][col].displayValue());

                if (col < 2) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (row < 2) {
                System.out.println("--+---+--");
            }
        }

        System.out.println();
    }
}