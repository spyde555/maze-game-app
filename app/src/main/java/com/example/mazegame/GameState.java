package com.example.mazegame;

/**
 * Holds the current game so the menu/result screens can
 * Start, Resume or Play-again the same maze. Simple singleton.
 */
public class GameState {

    // The MANDATORY example maze (4x4).
    // Cell [1][0] = 28 = 16 (start marker) + 8 (down) + 4 (up)  -> START ROOM
    // Cell [1][2] = 0                                            -> END ROOM
    private static final int[][] EXAMPLE = {
            {10,  8, 10,  9},
            {28,  1,  0, 12},
            {12, 10,  9, 13},
            { 6,  5,  6,  5}
    };

    private static GameState instance;

    private final Maze maze;
    private int row, col;
    private boolean inProgress;
    private boolean finished;

    private GameState() {
        maze = new Maze(EXAMPLE);
        int[] s = maze.findStart();
        row = s[0];
        col = s[1];
        inProgress = false;   // nothing started yet
        finished = false;
    }

    public static GameState get() {
        if (instance == null) instance = new GameState();
        return instance;
    }

    public Maze maze()        { return maze; }
    public int row()          { return row; }
    public int col()          { return col; }
    public boolean inProgress(){ return inProgress; }
    public boolean finished() { return finished; }

    /** Reset the player back to the start room and begin a new game. */
    public void newGame() {
        int[] s = maze.findStart();
        row = s[0];
        col = s[1];
        inProgress = true;
        finished = false;
    }

    /**
     * Attempt to move. Returns true if the move actually happened.
     * If the new room is the end room, the game is marked finished.
     */
    public boolean move(int direction) {
        if (!maze.canMove(row, col, direction)) return false; // invalid -> blocked
        switch (direction) {
            case Maze.LEFT:  col--; break;
            case Maze.RIGHT: col++; break;
            case Maze.UP:    row--; break;
            case Maze.DOWN:  row++; break;
        }
        if (maze.isEnd(row, col)) {
            finished = true;
            inProgress = false;
        }
        return true;
    }
}