package com.kce.game;

import java.util.Scanner;
import com.kce.game.service.GameService;

public class Main {

    public static void main(String[] args) {

        GameService game = new GameService();
        Scanner sc = new Scanner(System.in);

        while (!game.isGameOver()) {
            game.printBoard();
            System.out.print("Enter command (ST / LT / RT): ");
            String cmd = sc.nextLine();
            game.move(cmd);
        }

        System.out.println("Game Over!");
    }
}