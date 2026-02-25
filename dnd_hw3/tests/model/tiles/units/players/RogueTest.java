package model.tiles.units.players;

import control.game.Board;
import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import model.tiles.units.enemies.Monster;
import model.tiles.units.enemies.Trap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.Position;
import utils.generators.FixedGenerator;
import utils.generators.Generator;

import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
class RogueTest {
    private Rogue rogue;
    private Generator generator;
    private Monster monster;
    private Trap trapOutRange;
    private Board board;
    private Trap trap;

    @BeforeEach
    void setUp() {
        rogue = new Rogue("inon strongest psagot", 150, 50, 3,3);
        generator = new FixedGenerator();
        rogue.initialize(new Position(0,0), generator,null, message->System.out.println(message));
        monster = new Monster('M', "Monster", 100, 10, 5,5,6);
        trapOutRange = new Trap('T', "Trap", 100, 10, 5,5,6,9);
        monster.initialize(new Position(0,1), generator,null, message->System.out.println(message));
        trapOutRange.initialize(new Position(3,2), generator,null, message->System.out.println(message));
        trap = new Trap('T', "Trap", 100, 10, 5,5,6,9);
        trap.initialize(new Position(0,1), generator,null, message->System.out.println(message));
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(monster);
        enemies.add(trap);
        enemies.add(trapOutRange);
        List<Tile> tiles = new ArrayList<Tile>();
        tiles.add(rogue);
        tiles.add(monster);
        tiles.add(trap);
        tiles.add(trapOutRange);
        board = new Board(tiles,rogue,enemies,9);
    }

    @Test
    void levelUp() {
        rogue.addExperience(50);
        assertEquals(2, rogue.getLevel());
        assertEquals(0, rogue.getExperience());
        assertEquals(170, rogue.getHealth().getCapacity());
        assertEquals(64, rogue.getAttack());
        assertEquals(5, rogue.getDefense());
    }
    @Test
    void cast_healsWarrior() throws Exception {
        rogue.receiveDamage(50);
        rogue.cast(new ArrayList<Enemy>());
        assertEquals(101, rogue.getHealth().getCurrent());
    }

    @Test
    void cast_noEnemiesInRange() {
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(trapOutRange);
        int initialHealth = enemies.get(0).getHealth().getCurrent();
        try {
            rogue.cast(enemies);
        }
        catch (Exception e) {}
        assertEquals(initialHealth, enemies.get(0).getHealth().getCurrent());
    }

    @Test
    void cast_enemyInRange() {
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(monster);
        int initialHealth = enemies.get(0).getHealth().getCurrent();
        try {
            rogue.cast(enemies);
        }
        catch (Exception e) {}
        assertTrue(enemies.get(0).getHealth().getCurrent() < initialHealth);
    }
    @Test
    void cast_noEnemiesInRangeTrap() {
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(trapOutRange);
        int initialHealth = enemies.get(0).getHealth().getCurrent();
        try {
            rogue.cast(enemies);
        }
        catch (Exception e) {}
        assertEquals(initialHealth, enemies.get(0).getHealth().getCurrent());
    }

    @Test
    void cast_enemyInRangeTrap() {
        List<Enemy> enemies = new ArrayList<Enemy>();
        enemies.add(trap);
        int initialHealth = enemies.get(0).getHealth().getCurrent();
        try {
            rogue.cast(enemies);
        }
        catch (Exception e) {}
        assertTrue(enemies.get(0).getHealth().getCurrent() < initialHealth);
    }

}