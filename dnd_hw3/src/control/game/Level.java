package control.game;

import model.tiles.units.enemies.Enemy;
import model.tiles.units.players.Player;
import utils.callbacks.MessageCallback;
import utils.input.InputReader;

import java.util.List;

public class Level {
    private Board board;
    private Player player;
    private List<Enemy> enemies;
    private InputReader inputReader;
    private MessageCallback messageCallback;

    public Level(Board board, InputReader inputReader, MessageCallback messageCallback) {
        this.board = board;
        this.player = board.getPlayer();
        this.enemies = board.getEnemies();
        this.inputReader = inputReader;
        this.messageCallback = messageCallback;
    }

    public boolean run() {
        // each iteration is a game tick
        while (!isOver()) {
            displayLevel();

            char turn = inputReader.inputTurn();
            player.onGameTick(turn, enemies, board.getTiles());
            for (Enemy enemy : enemies) {
                enemy.onGameTick(player, board.getTiles());
            }
        }

        // display death on board with the stats of the player
        if (!player.isAlive()) {
            displayLevel();
        }

        return player.isAlive();
    }

    public boolean isOver() {
        return !player.isAlive() || this.enemies.isEmpty();
    }

    public void displayLevel() {
        this.messageCallback.send(this.board.toString());
        this.messageCallback.send(this.player.description());
    }
}
