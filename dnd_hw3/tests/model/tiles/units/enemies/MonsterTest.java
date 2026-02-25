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

class MonsterTest {
    private Warrior warrior;
    private Generator generator;
    private Monster m1;
    private Monster m2;
    private Monster m3;
    private Board board;

    @BeforeEach
    void setUp() {
        MessageCallback cb = msg -> {};
        generator = new FixedGenerator();

        warrior = new Warrior("soldier", 100, 10, 0, 3);
        warrior.initialize(new Position(4, 4), generator, null, cb);

        m1 = new Monster('m', "mike", 100, 150, 10, 20, 8);
        m1.initialize(new Position(1, 6), generator, null, cb);

        m2 = new Monster('b', "bull", 10, 10, 10, 30, 10);
        m2.initialize(new Position(0, 6), generator, null, cb);

        m3 = new Monster('s', "slime", 1000, 20, 20, 50, 5);
        m3.initialize(new Position(5, 4), generator, null, cb);

        int width = 10;
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(m1);
        enemies.add(m2);
        enemies.add(m3);
        List<Tile> tiles = new ArrayList<Tile>();
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                tiles.add(new Empty().initialize(new Position(i, j)));
            }
        }
        tiles.add(warrior);
        tiles.add(m1);
        tiles.add(m2);
        tiles.add(m3);
        board = new Board(tiles, warrior, enemies, width);
    }

    @Test
    void onGameTickGetCloser() {
        m1.onGameTick(board.getPlayer(), board.getTiles());

        assertEquals(100, warrior.getHealth().getCurrent(), "player shouldn't lose hp");
        assertEquals(0, m1.getPosition().compareTo(new Position(2, 6)), "enemy should be closer to player");
    }

    @Test
    void onGameTickInteractWithOtherEnemy() {
        m2.onGameTick(board.getPlayer(), board.getTiles());

        assertEquals(100, warrior.getHealth().getCurrent(), "player shouldn't lose hp");
        assertEquals(0, m2.getPosition().compareTo(new Position(0, 6)), "enemy shouldn't move");
    }

    @Test
    void onGameTickAttackPlayer() {
        m3.onGameTick(board.getPlayer(), board.getTiles());

        assertEquals(100 - m3.attack(), warrior.getHealth().getCurrent(), "player should lose hp");
        assertEquals(0, m3.getPosition().compareTo(new Position(5, 4)), "enemy shouldn't move");
    }
}