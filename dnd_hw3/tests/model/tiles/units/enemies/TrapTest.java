package model.tiles.units.enemies;

import control.game.Board;
import model.tiles.Empty;
import model.tiles.Tile;
import model.tiles.units.players.Warrior;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.Position;
import utils.callbacks.MessageCallback;
import utils.generators.FixedGenerator;
import utils.generators.Generator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrapTest {
    private Warrior warrior;
    private Generator generator;
    private Trap t1;
    private Trap t2;
    private Trap t3;
    private Board board;

    @BeforeEach
    void setUp() {
        MessageCallback cb = msg -> {};
        generator = new FixedGenerator();

        warrior = new Warrior("soldier", 100, 10, 0, 3);
        warrior.initialize(new Position(4, 4), generator, null, cb);

        t1 = new Trap('b', "bomb", 1, 100, 0, 20, 1, 1);
        t1.initialize(new Position(1, 6), generator, null, cb);

        t2 = new Trap('k', "knives", 100, 10, 10, 20, 3, 1);
        t2.initialize(new Position(5, 5), generator, null, cb);

        int width = 10;
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(t1);
        enemies.add(t2);
        List<Tile> tiles = new ArrayList<Tile>();
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                tiles.add(new Empty().initialize(new Position(i, j)));
            }
        }
        tiles.add(warrior);
        tiles.add(t1);
        tiles.add(t2);
        board = new Board(tiles, warrior, enemies, width);
    }

    @Test
    void onGameTickVisible() {
        t1.onGameTick(board.getPlayer(), board.getTiles());

        assertTrue(t1.isVisible());
        assertEquals(100, warrior.getHealth().getCurrent(), "player shouldn't lose hp");
    }

    @Test
    void onGameTickInvisible() {
        t1.onGameTick(board.getPlayer(), board.getTiles());
        t1.onGameTick(board.getPlayer(), board.getTiles());

        assertFalse(t1.isVisible());
        assertEquals(100, warrior.getHealth().getCurrent(), "player shouldn't lose hp");
    }

    @Test
    void onGameTickAttack() {
        t2.onGameTick(board.getPlayer(), board.getTiles());

        assertEquals(100 - t2.attack(), warrior.getHealth().getCurrent(), "player should lose hp");
    }
}