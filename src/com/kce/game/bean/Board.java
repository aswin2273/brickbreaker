package com.kce.game.bean;   

public class Board {

    private int size = 7;
    private Brick[][] bricks;

    public Board() {
        bricks = new Brick[size][size];
        initializeBricks();
    }

    private void initializeBricks() {

        int[][] positions = {
                {2,2}, {2,3}, {2,4},
                {3,2}, {3,3}, {3,4}
        };

        for (int[] pos : positions) {
            bricks[pos[0]][pos[1]] = new Brick(1);
        }
    }

    public int getSize() {
        return size;
    }

    public Brick[][] getBricks() {
        return bricks;
    }
}