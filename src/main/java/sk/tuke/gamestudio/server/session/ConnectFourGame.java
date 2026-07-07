package sk.tuke.gamestudio.server.session;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;
import sk.tuke.gamestudio.game.connectfour.core.Bot;
import sk.tuke.gamestudio.game.connectfour.core.Field;
import sk.tuke.gamestudio.game.connectfour.core.FieldState;
import sk.tuke.gamestudio.game.connectfour.core.TileState;

/**
 * The Connect Four match running in the current HTTP session: the board, the
 * bot opponent, and per-game bookkeeping (move count, last move highlight,
 * whose turn it is). Keeps game rules out of the web controller.
 */
@Component
@SessionScope
public class ConnectFourGame {

    private Field field = new Field();
    private final Bot bot = new Bot();

    private int lastMoveRow = -1;
    private int lastMoveColumn = -1;
    private boolean lastMoveWasPlayer;
    private int moveCount;

    public void restart() {
        field = new Field();
        lastMoveRow = -1;
        lastMoveColumn = -1;
        lastMoveWasPlayer = false;
        moveCount = 0;
    }

    /**
     * Drops the player's counter into the given column.
     *
     * @return true if the move was applied; false for an out-of-range or full
     *         column, or when the game is already over
     */
    public boolean playerMove(int column) {
        if (column < 0 || column >= field.getColumnCount()
                || field.getState() != FieldState.PLAYING
                || field.isColumnFull(column)) {
            return false;
        }
        TileState[][] before = snapshot();
        field.setTile(column, TileState.PLAYER_1);
        moveCount++;
        detectLastMove(before);
        lastMoveWasPlayer = true;
        return true;
    }

    /**
     * Lets the bot play its counter, if the game is still running.
     *
     * @return true if the bot made a move
     */
    public boolean botMove() {
        if (field.getState() != FieldState.PLAYING) {
            return false;
        }
        TileState[][] before = snapshot();
        bot.makeMove(field);
        detectLastMove(before);
        lastMoveWasPlayer = false;
        return true;
    }

    public Field getField() {
        return field;
    }

    public FieldState getState() {
        return field.getState();
    }

    public int getMoveCount() {
        return moveCount;
    }

    public boolean isPlayerTurn() {
        return !lastMoveWasPlayer;
    }

    /** True while the player has just moved and the bot's reply is due. */
    public boolean isBotTurnPending() {
        return lastMoveWasPlayer && field.getState() == FieldState.PLAYING;
    }

    public boolean isLastMove(int row, int column) {
        return row == lastMoveRow && column == lastMoveColumn;
    }

    private TileState[][] snapshot() {
        int rows = field.getRowCount();
        int columns = field.getColumnCount();
        TileState[][] tiles = new TileState[rows][columns];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                tiles[r][c] = field.getTile(r, c);
            }
        }
        return tiles;
    }

    private void detectLastMove(TileState[][] before) {
        lastMoveRow = -1;
        lastMoveColumn = -1;
        for (int r = 0; r < field.getRowCount(); r++) {
            for (int c = 0; c < field.getColumnCount(); c++) {
                if (before[r][c] == TileState.EMPTY && field.getTile(r, c) != TileState.EMPTY) {
                    lastMoveRow = r;
                    lastMoveColumn = c;
                }
            }
        }
    }
}
