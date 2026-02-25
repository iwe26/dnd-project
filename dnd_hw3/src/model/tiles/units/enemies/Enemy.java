package model.tiles.units.enemies;

import model.tiles.Tile;
import model.tiles.units.Unit;
import model.tiles.units.players.Player;
import utils.EnemyDeathPublisher;
import utils.EnemyDeathSubscriber;
import utils.Position;
import utils.SwapSubscriber;

import java.util.Map;

public abstract class Enemy extends Unit implements EnemyDeathPublisher {
    protected int experienceValue;
    protected EnemyDeathSubscriber enemyDeathSubscriber;

    public Enemy(char tile, String name, int hitPoints, int attack, int defense, int experienceValue) {
        super(tile, name, hitPoints, attack, defense);
        this.experienceValue = experienceValue;
    }

    public void enemyDeathSubscribe(EnemyDeathSubscriber subscriber) {
        this.enemyDeathSubscriber = subscriber;
    }

    public int experienceValue() {
        return experienceValue;
    }

    @Override
    public void accept(Unit unit) {
        unit.visit(this);
    }

    public void visit(Enemy e){
        // Do nothing
    }

    /**
     * Fight the player.
     * @param p: the player that this enemy visits on the board.
     */
    public void visit(Player p){
        battle(p);
        if (!p.isAlive()){
            p.onDeath();
        }
    }

    public abstract void onGameTick(Player player, Map<Position, Tile> tiles);

    @Override
    public void onDeath() {
        notifyDeath();
        messageCallback.send(name + " died.");
    }

    @Override
    public void notifyDeath() {
        this.enemyDeathSubscriber.updateDeath(this);
    }
}
