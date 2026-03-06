package com.kce.game.service;

import com.kce.game.bean.*;
import com.kce.game.bean.Brick;
import com.kce.game.bean.Board;

public class GameService {

    private Board board;
    private Ball ball;
    private int ballCount = 5;

    public GameService() {
        board = new Board();
        ball = new Ball(6, 3);
    }

    public void printBoard() {

        int size = board.getSize();
        Brick[][] bricks = board.getBricks();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                if (i == 0 || j == 0 || j == size - 1) {
                    System.out.print("W ");
                }
                else if (i == size - 1) {
                    if (j == ball.getCol()) {
                        System.out.print("o ");
                    } else {
                        System.out.print("g ");
                    }
                }
                else if (bricks[i][j] != null) {
                    System.out.print(bricks[i][j].getStrength() + " ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        System.out.println("Ball count: " + ballCount);
    }

    public void move(String command) {

        int dRow = 0, dCol = 0;

        if (command.equalsIgnoreCase("ST")) {
            dRow = -1; dCol = 0;
        }
        else if (command.equalsIgnoreCase("LT")) {
            dRow = -1; dCol = -1;
        }
        else if (command.equalsIgnoreCase("RT")) {
            dRow = -1; dCol = 1;
        }
        else {
            System.out.println("Invalid command");
            return;
        }

        Brick[][] bricks = board.getBricks();

        int newRow = ball.getRow();
        int newCol = ball.getCol();

        while (true) {
            newRow += dRow;
            newCol += dCol;

            if (newCol == 0 || newCol == board.getSize()-1 || newRow == 0) {
                break;
            }

            if (bricks[newRow][newCol] != null) {
                bricks[newRow][newCol].hit();

                if (bricks[newRow][newCol].isDestroyed()) {
                    bricks[newRow][newCol] = null;
                }
                break;
            }
        }

        ball.resetToInitial();
        ballCount--;
    }

    public boolean isGameOver() {
        return ballCount <= 0;
    }
}