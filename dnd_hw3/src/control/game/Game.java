package control.game;

import control.initializers.LevelInitializer;
import control.initializers.TileFactory;
import model.tiles.units.players.Player;
import utils.callbacks.MessageCallback;
import utils.generators.Generator;
import utils.input.InputReader;

import java.io.File;
import java.util.List;

public class Game {
    private Level currentLevel;
    private LevelInitializer levelInitializer;
    private int numOfLevels;
    private String levelsPath;
    private InputReader inputReader;
    private TileFactory tileFactory;
    private MessageCallback messageCallback;
    private Generator generator;
    private final String FILE = "level";

    public Game(String levelsPath) {
        this.levelsPath = levelsPath;
        this.tileFactory = new TileFactory();
        this.levelInitializer = new LevelInitializer(tileFactory);
    }

    public void setupGame(Generator generator, MessageCallback messageCallback, InputReader inputReader) throws Exception {
        this.generator = generator;
        this.inputReader = inputReader;
        this.messageCallback = messageCallback;
        this.numOfLevels = getNumOfLevels();
    }

    public void selectPlayer() {
        StringBuilder playerSelectionSb = new StringBuilder();
        playerSelectionSb.append("Select player\n");

        List<Player> playerList = tileFactory.getPlayersList();
        for (int i = 0; i < playerList.size(); i++) {
            playerSelectionSb.append(i + 1).append(". ").append(playerList.get(i).description()).append("\n");
        }

        messageCallback.send(playerSelectionSb.toString());
        int playerID = inputReader.inputNumberInRange(1, playerList.size());
        this.levelInitializer.init(playerID, inputReader, generator, null, messageCallback);
    }

    public boolean run() {
        boolean isPlayerAlive = true;

        for (int i = 1; i <= numOfLevels && isPlayerAlive; i++) {
            currentLevel = levelInitializer.initLevel(levelsPath + '\\' + FILE + i + ".txt");
            isPlayerAlive = currentLevel.run();
        }

        // display the level after the win
        if (isPlayerAlive) {
            currentLevel.displayLevel();
        }

        return isPlayerAlive;
    }

    private int getNumOfLevels() throws Exception {
        File directory = new File(this.levelsPath);
        int levels = 0;
        if (directory.isDirectory()) {
            String[] files = directory.list();
            if (files != null)
                levels = files.length;
            else
                throw new Exception("An error occurred while listing files.");
        }
        else {
            throw new Exception("The specified path is not a directory.");
        }

        return levels;
    }
}
