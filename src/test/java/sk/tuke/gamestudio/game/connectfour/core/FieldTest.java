package sk.tuke.gamestudio.game.connectfour.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FieldTest {

    @Test
    void testInitialFieldIsEmpty() {
        Field field = new Field();
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                Assertions.assertEquals(TileState.EMPTY, field.getTile(r, c));
            }
        }
    }

    @Test
    void testSetTileAndGetTile() {
        Field field = new Field();
        assertTrue(field.setTile(0, TileState.PLAYER_1));
        assertEquals(TileState.PLAYER_1, field.getTile(5, 0));
    }

    @Test
    void testColumnFull() {
        Field field = new Field();
        for (int i = 0; i < 6; i++) {
            assertTrue(field.setTile(0, TileState.PLAYER_2));
        }
        assertFalse(field.setTile(0, TileState.PLAYER_2));
        assertTrue(field.isColumnFull(0));
    }



}
