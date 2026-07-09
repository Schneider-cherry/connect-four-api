package sk.tuke.gamestudio.game.connectfour.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BotTest {

    @Test
    void testBotMakesValidMove() {
        Field field = new Field();
        Bot bot = new Bot();

        bot.makeMove(field);

        boolean foundMove = false;
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                if (field.getTile(r, c) == TileState.PLAYER_2) {
                    foundMove = true;
                    break;
                }
            }
        }

        assertTrue(foundMove, "Bot should place at least one tile");
    }

    @Test
    void testBotAvoidsFullColumn() {
        Field field = new Field();
        for (int i = 0; i < 6; i++) {
            field.setTile(0, TileState.PLAYER_1);
        }

        Bot bot = new Bot();
        bot.makeMove(field);

        assertNotEquals(TileState.PLAYER_2, field.getTile(0, 0));
    }
}
