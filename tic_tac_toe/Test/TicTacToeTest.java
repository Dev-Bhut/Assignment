package com.tss.tic_tac_toe.Test;

import java.util.Scanner;

import com.tss.tic_tac_toe.entity.Board;
import com.tss.tic_tac_toe.entity.PlayerSymbol;
import com.tss.tic_tac_toe.exception.BoardFullException;
import com.tss.tic_tac_toe.exception.CellAlreadyFilledException;
import com.tss.tic_tac_toe.exception.InvalidPositionException;
import com.tss.tic_tac_toe.service.GameService;

public class TicTacToeTest {

    public static void main(String[] args) {

        Board board = new Board();

        GameService gameService = new GameService();

        Scanner scanner = new Scanner(System.in);

        PlayerSymbol currentPlayer = PlayerSymbol.X;

        boolean gameOver = false;

        while (!gameOver) {

            gameService.printBoard(board);

            try {
                System.out.println("Player " + currentPlayer + " Enter Position (1-9):");
                int position = scanner.nextInt();
                gameService.makeMove(board, position, currentPlayer);

                if (gameService.hasWon(board, currentPlayer)) {
                    gameService.printBoard(board);
                    System.out.println("Player " + currentPlayer + " Won!");
                    gameOver = true;
                } else if (board.isBoardFull()) {
                    gameService.printBoard(board);
                    System.out.println("Match Draw!");
                    gameOver = true;
                } else {
                    currentPlayer = currentPlayer.nextPlayer();
                }

            } catch (InvalidPositionException e) {
                System.out.println(e.getMessage());
            } catch (CellAlreadyFilledException e) {
                System.out.println(e.getMessage());
            } catch (BoardFullException e) {
                System.out.println(e.getMessage());
                gameOver = true;
            }
        }

        scanner.close();
    }
}