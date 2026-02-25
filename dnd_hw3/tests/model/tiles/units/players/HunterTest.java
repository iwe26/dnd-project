package model.tiles.units.players;

import control.game.Board;
import model.tiles.Empty;
import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import model.tiles.units.enemies.Monster;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.Position;
import utils.callbacks.MessageCallback;
import utils.generators.FixedGenerator;
import utils.generators.Generator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HunterTest {
    private Hunter hunter;
    private Generator generator;
    private Monster m1;
    private Monster m2;
    private Monster m3;
    private Board board;

    @BeforeEach
    void setUp() {
        MessageCallback cb = msg -> {};
        generator = new FixedGenerator();

        hunter = new Hunter("bow", 150, 30, 10, 4);
        hunter.initialize(new Position(1, 1), generator, null, cb);

        m1 = new Monster('m', "mike", 100, 150, 0, 20, 8);
        m1.initialize(new Position(1, 3), generator, null, cb);

        m2 = new Monster('b', "bull", 10, 10, 10, 30, 10);
        m2.initialize(new Position(0, 6), generator, null, cb);

        m3 = new Monster('s', "slime", 1000, 20, 20, 50, 5);
        m3.initialize(new Position(4, 4), generator, null, cb);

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
        tiles.add(hunter);
        tiles.add(m1);
        tiles.add(m2);
        tiles.add(m3);
        board = new Board(tiles, hunter, enemies, width);
    }

    @Test
    void levelUp() {
        hunter.addExperience(50);
        assertEquals(2, hunter.getLevel());
        assertEquals(0, hunter.getExperience());
        assertEquals(170, hunter.getHealth().getCapacity());
        assertEquals(42, hunter.getAttack());
        assertEquals(14, hunter.getDefense());
        assertEquals(30, hunter.getArrows());
    }

    @Test
    void cast_noEnemiesInRange() {
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(m2);
        int initialHealth = enemies.get(0).getHealth().getCurrent();
        try {
            hunter.cast(enemies);
        }
        catch (Exception e) {}
        assertEquals(initialHealth, enemies.get(0).getHealth().getCurrent());
    }

    @Test
    void cast_enemyInRange() {
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(m1);
        enemies.add(m3);
        int initialHealth = m1.getHealth().getCurrent();
        try {
            hunter.cast(enemies);
        }
        catch (Exception e) {}
        assertTrue(m1.getHealth().getCurrent() < initialHealth);

        assertEquals(100 - hunter.getAttack(), m1.getHealth().getCurrent(), "mike should lose hp");
        assertEquals(1000, m3.getHealth().getCurrent(), "slime shouldn't lose hp");
    }

}