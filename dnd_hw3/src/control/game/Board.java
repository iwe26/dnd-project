package control.game;

import model.tiles.Empty;
import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import model.tiles.units.players.Player;
import utils.EnemyDeathSubscriber;
import utils.Position;
import utils.SwapSubscriber;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Board implements SwapSubscriber, EnemyDeathSubscriber {
    private Map<Position, Tile> board;
    private Player player;
    private List<Enemy> enemies;
    private final int width;

    public Board(List<Tile> tiles, Player p, List<Enemy> enemies, int width){
        this.player = p;
        this.enemies = enemies;
        this.width = width;
        this.board = new TreeMap<>();
        for(Tile t : tiles){
            board.put(t.getPosition(), t);
            t.swapSubscribe(this);
        }

        for (Enemy enemy : enemies) {
            enemy.enemyDeathSubscribe(this);
        }
    }

    public Map<Position, Tile> getTiles() {
        return board;
    }

    public Player getPlayer() {
        return player;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int tileCount = 0;
        for(Map.Entry<Position, Tile> entry : board.entrySet()){
            tileCount++;
            sb.append(entry.getValue().toString());
            if (tileCount % width == 0) { //entry.getKey().getX() == width-1
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public void updateSwap(Tile tile1, Tile tile2) {
        // swaps positions between 2 tiles.
        // assumes that the positions haven't changed yet
        this.board.put(tile1.getPosition(), tile2);
        this.board.put(tile2.getPosition(), tile1);
    }

    @Override
    public void updateDeath(Enemy enemy) {
        this.enemies.remove(enemy);
        this.board.put(enemy.getPosition(), new Empty().initialize(enemy.getPosition()));
    }
}
