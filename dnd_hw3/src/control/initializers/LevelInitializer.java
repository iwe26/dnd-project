package control.initializers;

import control.game.Board;
import control.game.Level;
import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import model.tiles.units.players.Player;
import utils.Position;
import utils.callbacks.DeathCallback;
import utils.callbacks.MessageCallback;
import utils.generators.Generator;
import utils.input.InputReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

public class LevelInitializer {
    private int playerID; // the value will tell us which type of player to build (mage, warrior....)
    private Player player;
    private TileFactory tileFactory;
    private Generator generator;
    private DeathCallback deathCallback;
    private MessageCallback messageCallback;
    private InputReader inputReader;

    public LevelInitializer(TileFactory tileFactory){
        this.playerID = 0;
        this.player = null;
        this.tileFactory = tileFactory;
    }

    public void init(int playerID, InputReader inputReader, Generator generator, DeathCallback deathCallback, MessageCallback messageCallback) {
        this.playerID = playerID;
        this.inputReader = inputReader;
        this.generator = generator;
        this.deathCallback = deathCallback;
        this.messageCallback = messageCallback;
    }

    public Level initLevel(String levelPath) {
        List<String> lines;
        List<Tile> tiles = new LinkedList<>();
        List<Enemy> enemies = new LinkedList<>();

        try {
            lines = Files.readAllLines(Paths.get(levelPath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        int x = 0, y = 0;

        for(String line : lines) {
            for(char c : line.toCharArray()) {
                Position position = new Position(x, y);
                switch(c) {
                    case '.':
                        // create empty tile
                        tiles.add(tileFactory.produceEmpty(position));
                        break;
                    case '#':
                        // create wall tile
                        tiles.add(tileFactory.produceWall(position));
                        break;
                    case '@':
                        // create player tile
                        initPlayer(position);
                        tiles.add(player);
                        break;
                    default:
                        // create enemy tile
                        Enemy enemy = tileFactory.produceEnemy(c, position, generator, deathCallback, messageCallback);
                        tiles.add(enemy);
                        enemies.add(enemy);
                        break;
                }
                x++;
            }
            y++;
            x = 0;
        }

        Board board = new Board(tiles, player, enemies, lines.get(0).length());
        return new Level(board, inputReader, messageCallback);
    }

    private void initPlayer(Position position){
        if (player == null) {
            player = tileFactory.producePlayer(playerID, position, generator, deathCallback, messageCallback);
        }
        else
            player = tileFactory.producePlayer(position);
    }
}
