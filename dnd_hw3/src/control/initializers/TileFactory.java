package control.initializers;

import model.tiles.Empty;
import model.tiles.Tile;
import model.tiles.Wall;
import model.tiles.units.enemies.Enemy;
import model.tiles.units.enemies.Monster;
import model.tiles.units.enemies.Trap;
import model.tiles.units.players.*;
import utils.Position;
import utils.callbacks.DeathCallback;
import utils.callbacks.MessageCallback;
import utils.generators.Generator;

import java.util.*;
import java.util.function.Supplier;

public class TileFactory {
    private Player p; // the single instance of the player in the game

    // the player ID will be the key to access the corresponding player supplier
    private static final List<Supplier<Player>> playerTypes = Arrays.asList(
            () -> new Warrior("Jon Snow", 300, 30, 4, 3),
            () -> new Warrior("The Hound", 400, 20, 6, 5),
            () -> new Mage("Melisandre", 100, 5, 1, 300, 30, 15, 5, 6),
            () -> new Mage("Thoros of Myr", 250, 25, 4, 150, 20, 20, 3, 4),
            () -> new Rogue("Arya Stark", 150, 40, 2, 20),
            () -> new Rogue("Bronn", 250, 35, 3, 50),
            () -> new Hunter("Ygritte", 220, 30, 2, 6)
    );

    // the enemies char will be the key to access the corresponding supplier
    private static final Map<Character, Supplier<Enemy>> enemyTypes = Map.ofEntries(
            Map.entry('s', () -> new Monster('s', "Lannister Solider", 80, 8, 3, 25, 3)),
            Map.entry('k', () -> new Monster('k', "Lannister Knight", 200, 14, 8, 50, 4)),
            Map.entry('q', () -> new Monster('q', "Queen’s Guard", 400, 20, 15, 100, 5)),
            Map.entry('z', () -> new Monster('z', "Wright", 600, 30, 15, 100, 3)),
            Map.entry('b', () -> new Monster('b', "Bear-Wright", 1000, 75, 30, 250, 4)),
            Map.entry('g', () -> new Monster('g', "Giant-Wright", 1500, 100, 40, 500, 5)),
            Map.entry('w', () -> new Monster('w', "White Walker", 2000, 150, 50, 1000, 6)),
            Map.entry('M', () -> new Monster('M', "The Mountain", 1000, 60, 25, 500, 6)),
            Map.entry('C', () -> new Monster('C', "Queen Cersei", 100, 10, 10, 1000, 1)),
            Map.entry('K', () -> new Monster('K', "Night’s King", 5000, 300, 150, 5000, 8)),
            Map.entry('B', () -> new Trap('B', "Bonus Trap", 1, 1, 1, 250, 1, 5)),
            Map.entry('Q', () -> new Trap('Q', "Queen’s Trap", 250, 50, 10, 100, 3, 7)),
            Map.entry('D', () -> new Trap('D', "Death Trap", 500, 100, 20, 250, 1, 10))
    );

    // c'tor
    public TileFactory(){
    }

    public Player producePlayer(int playerID, Position position, Generator generator, DeathCallback dc, MessageCallback mc){
        Supplier<Player> supp = playerTypes.get(playerID-1);
        this.p = supp.get();
        this.p.initialize(position, generator, dc, mc);
        return this.p;
    }

    public Player producePlayer(Position position) {
        this.p.initialize(position);
        return this.p;
    }

    public Player producePlayer(){
        return this.p;
    }

    // we can decide later if we want to initialize enemies in this class, or later (then remove the non-char parameters)
    public Enemy produceEnemy(char tile, Position position, Generator generator, DeathCallback dc, MessageCallback mc){
        Enemy e = enemyTypes.get(tile).get();
        e.initialize(position, generator, dc, mc);
        return e;
    }

    public Empty produceEmpty(Position p) {
        Empty empty = new Empty();
        empty.initialize(p);
        return empty;
    }

    public Wall produceWall(Position p) {
        Wall wall = new Wall();
        wall.initialize(p);
        return wall;
    }

    public List<Player> getPlayersList() {
        List<Player> players = new ArrayList<>(playerTypes.size());

        for (Supplier<Player> sup : playerTypes){
            players.add(sup.get());
        }

        return players;
    }
}
