package sk.tuke.gamestudio.game.connectfour.core;

import java.awt.Point;
import java.util.Random;

public class Bot {
    private final Random random = new Random();

    public void makeMove(Field field) {
        for (int col = 0; col < field.getColumnCount(); col++) {
            if (tryWin(field, col)) return;
        }

        for (int col = 0; col < field.getColumnCount(); col++) {
            if (tryBlock(field, col)) return;
        }

        int bestCol = -1;
        int bestScore = -1;
        for (int col = 0; col < field.getColumnCount(); col++) {
            if (field.isColumnFull(col)) continue;
            int row = field.getNextEmptyRow(col);
            Field copy = new Field(field);
            copy.setTile(col, TileState.PLAYER_2);
            int score = evaluatePosition(copy, row, col);
            if (score > bestScore) {
                bestScore = score;
                bestCol = col;
            }
        }
        if (bestCol != -1 && bestScore > 1) {
            field.setTile(bestCol, TileState.PLAYER_2);
            return;
        }

        int center = field.getColumnCount() / 2;
        if (!field.isColumnFull(center)) {
            field.setTile(center, TileState.PLAYER_2);
            return;
        }

        int col;
        do {
            col = random.nextInt(field.getColumnCount());
        } while (field.isColumnFull(col));
        field.setTile(col, TileState.PLAYER_2);
    }

    private boolean tryWin(Field field, int col) {
        if (!field.isColumnFull(col)) {
            Field copy = new Field(field);
            copy.setTile(col, TileState.PLAYER_2);
            if (copy.getState() == FieldState.SOLVED) {
                field.setTile(col, TileState.PLAYER_2);
                return true;
            }
        }
        return false;
    }

    private boolean tryBlock(Field field, int col) {
        if (!field.isColumnFull(col)) {
            Field copy = new Field(field);
            copy.setTile(col, TileState.PLAYER_1);
            if (copy.getState() == FieldState.SOLVED) {
                field.setTile(col, TileState.PLAYER_2);
                return true;
            }
        }
        return false;
    }

    /**
     * Оцінює позицію за довжиною найтривкішого зв'язного ланцюжка власних фішок
     * у будь-якому з 4 напрямків.
     */
    private int evaluatePosition(Field field, int row, int col) {
        int maxLen = 0;
        int[][] dirs = {{1,0},{0,1},{1,1},{1,-1}};
        for (var d : dirs) {
            int len = 1
                    + count(field, row, col, d[0], d[1], TileState.PLAYER_2)
                    + count(field, row, col, -d[0], -d[1], TileState.PLAYER_2);
            if (len > maxLen) {
                maxLen = len;
            }
        }
        return maxLen;
    }

    /**
     * Рахує кількість сусідніх фішок гравця на напрямку (dr,dc)
     */
    private int count(Field field, int r, int c, int dr, int dc, TileState player) {
        int cnt = 0;
        int rr = r + dr, cc = c + dc;
        while (rr >= 0 && rr < field.getRowCount()
                && cc >= 0 && cc < field.getColumnCount()
                && field.getTile(rr, cc) == player) {
            cnt++;
            rr += dr;
            cc += dc;
        }
        return cnt;
    }
}
