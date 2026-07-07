package sk.tuke.gamestudio.game.connectfour.core;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The 6x7 Connect Four board and its rules: dropping counters, win/draw
 * detection, and the positions of the winning line.
 */
public class Field {
    private final int rows = 6;
    private final int cols = 7;
    private final TileState[][] tiles;
    private FieldState state;

    private List<Point> winPositions = Collections.emptyList();

    public Field() {
        tiles = new TileState[rows][cols];
        state = FieldState.PLAYING;
        initializeField();
    }

    public Field(Field other) {
        this.tiles = new TileState[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                this.tiles[r][c] = other.tiles[r][c];
            }
        }
        this.state = other.state;
        this.winPositions = new ArrayList<>(other.winPositions);
    }

    private void initializeField() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                tiles[r][c] = TileState.EMPTY;
            }
        }
    }


    public List<Point> getWinPositions() {
        return winPositions;
    }

    public int getColumnCount() {
        return cols;
    }

    /**
     * Drops the player's counter into the given column and updates the game
     * state: {@code SOLVED} (with {@code winPositions} filled) on a win,
     * {@code FAILED} when the board fills up without a winner.
     *
     * @return true if the counter was placed, false if the column is full
     */
    public boolean setTile(int column, TileState player) {
        for (int r = rows - 1; r >= 0; r--) {
            if (tiles[r][column] == TileState.EMPTY) {
                tiles[r][column] = player;
                if (checkWin(r, column, player)) {
                    state = FieldState.SOLVED;
                    winPositions = calculateWinPositions(r, column, player);
                } else if (isFull() && state == FieldState.PLAYING) {
                    state = FieldState.FAILED;
                }
                return true;
            }
        }
        return false;
    }

    public boolean isFull() {
        for (int c = 0; c < cols; c++) {
            if (tiles[0][c] == TileState.EMPTY) {
                return false;
            }
        }
        return true;
    }

    public int getRowCount() {
        return rows;
    }

    private boolean checkWin(int r, int c, TileState player) {
        return checkDirection(r, c, 1, 0, player) ||
                checkDirection(r, c, 0, 1, player) ||
                checkDirection(r, c, 1, 1, player) ||
                checkDirection(r, c, 1, -1, player);
    }

    private boolean checkDirection(int r, int c, int dr, int dc, TileState player) {
        int count = 1;
        count += countTiles(r, c, dr, dc, player);
        count += countTiles(r, c, -dr, -dc, player);
        return count >= 4;
    }

    private int countTiles(int r, int c, int dr, int dc, TileState player) {
        int count = 0;
        int row = r + dr, col = c + dc;
        while (isValid(row, col) && tiles[row][col] == player) {
            count++;
            row += dr;
            col += dc;
        }
        return count;
    }

    /** Collects all board positions forming the winning line. */
    private List<Point> calculateWinPositions(int r, int c, TileState player) {
        int[][] dirs = {{1,0},{0,1},{1,1},{1,-1}};
        for (int[] d : dirs) {
            int dr = d[0], dc = d[1];
            if (checkDirection(r, c, dr, dc, player)) {
                List<Point> pts = new ArrayList<>();
                collect(r, c, dr, dc, player, pts);
                collect(r, c, -dr, -dc, player, pts);
                pts.add(new Point(r, c));
                return pts;
            }
        }
        return Collections.emptyList();
    }

    public int getNextEmptyRow(int column) {
        for (int r = rows - 1; r >= 0; r--) {
            if (tiles[r][column] == TileState.EMPTY) {
                return r;
            }
        }
        return -1;
    }

    private void collect(int r, int c, int dr, int dc, TileState player, List<Point> pts) {
        int nr = r + dr, nc = c + dc;
        while (isValid(nr, nc) && tiles[nr][nc] == player) {
            pts.add(new Point(nr, nc));
            nr += dr;
            nc += dc;
        }
    }

    private boolean isValid(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public TileState getTile(int r, int c) {
        return tiles[r][c];
    }

    public FieldState getState() {
        return state;
    }

    public boolean isColumnFull(int column) {
        return tiles[0][column] != TileState.EMPTY;
    }
}
