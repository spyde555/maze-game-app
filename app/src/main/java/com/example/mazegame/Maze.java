package com.example.mazegame;

/**
 * Maze model. The maze is a 2D array of integers.
 * Each cell value encodes the available doors with a bitmask.
 */
public class Maze {

    // Door bit flags
    public static final int LEFT  = 1;   // 2^0  door to the left
    public static final int RIGHT = 2;   // 2^1  door to the right
    public static final int UP    = 4;   // 2^2  door up
    public static final int DOWN  = 8;   // 2^3  door down
    public static final int START = 16;  // 2^4  START MARKER (not a door!)

    // Only these bits count as doors. Used to ignore the start marker (16).
    private static final int DOOR_MASK = LEFT | RIGHT | UP | DOWN; // = 15

    private final int[][] grid;

    public Maze(int[][] grid) {
        this.grid = grid;
    }

    public int rows() { return grid.length; }
    public int cols() { return grid[0].length; }
    public int valueAt(int r, int c) { return grid[r][c]; }

    /** Doors available from a room, with the start-marker bit stripped out. */
    public int doorsAt(int r, int c) {
        return grid[r][c] & DOOR_MASK;
    }

    /** A room is the start room if it contains bit 16. */
    public boolean isStart(int r, int c) {
        return (grid[r][c] & START) != 0;
    }

    /** The end room is the cell whose value is exactly 0. */
    public boolean isEnd(int r, int c) {
        return grid[r][c] == 0;
    }

    public boolean inBounds(int r, int c) {
        return r >= 0 && r < rows() && c >= 0 && c < cols();
    }

    /**
     * Can we leave the CURRENT room in the given direction?
     * Checks the current room's bitmask AND the grid boundary.
     * We never look at the destination room's doors, so one-way moves work.
     */
    public boolean canMove(int r, int c, int direction) {
        if ((doorsAt(r, c) & direction) == 0) return false; // no door here
        int nr = r, nc = c;
        switch (direction) {
            case LEFT:  nc--; break;
            case RIGHT: nc++; break;
            case UP:    nr--; break;
            case DOWN:  nr++; break;
        }
        return inBounds(nr, nc); // block moves that leave the grid
    }

    /** Find the start room (first cell containing the start bit). */
    public int[] findStart() {
        for (int r = 0; r < rows(); r++) {
            for (int c = 0; c < cols(); c++) {
                if (isStart(r, c)) return new int[]{r, c};
            }
        }
        return new int[]{0, 0}; // fallback if no marker present
    }
}