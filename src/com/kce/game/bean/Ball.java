package com.kce.game.bean;

public class Ball {

    private int row;
    private int col;

    public Ball(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
    public void resetToInitial() {
        this.row = 6;
        this.col = 3;
    }

	public void resetToInitial1() {
		// TODO Auto-generated method stub
		
	}
}