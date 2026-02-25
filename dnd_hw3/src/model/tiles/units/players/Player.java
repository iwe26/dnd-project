package model.tiles.units.players;

import model.tiles.Tile;
import model.tiles.units.Unit;
import model.tiles.units.enemies.Enemy;
import utils.Position;
import model.resources.Resource;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class Player extends Unit {
    public static final char PLAYER_TILE = '@';
    public static final char DEAD_PLAYER_TILE = 'X';
    protected static final int LEVEL_REQUIREMENT = 50;
    protected static final int HEALTH_GAIN = 10;
    protected static final int ATTACK_GAIN = 4;
    protected static final int DEFENSE_GAIN = 1;
    protected static final char LEFT = 'a';
    protected static final char RIGHT = 'd';
    protected static final char UP = 'w';
    protected static final char DOWN = 's';
    protected static final char SPECIAL_ABILITY = 'e';
    protected static final char STAND_STILL = 'q';

    protected int level;
    protected int experience;
    protected Resource resource;

    public Player(String name, int hitPoints, int attack, int defense) {
        super(PLAYER_TILE, name, hitPoints, attack, defense);
        this.level = 1;
        this.experience = 0;
    }

    public void addExperience(int experienceValue){
        this.experience += experienceValue;
        messageCallback.send(name + " gained " + experienceValue + " experience.");

        while (experience >= levelRequirement()) {
            levelUp();
        }
    }

    public int getExperience() {
        return experience;
    }

    public int getLevel() {
        return level;
    }

    public void levelUp(){
        this.experience -= levelRequirement();
        this.level++;
        int healthGain = healthGain();
        int attackGain = attackGain();
        int defenseGain = defenseGain();
        health.increaseMax(healthGain);
        health.heal();
        attack += attackGain;
        defense += defenseGain;

        // send level up info
        Object[] args = {name, level, healthGain, attackGain, defenseGain};
        MessageFormat format = new MessageFormat("{0} reached level {1}: +{2} Health, +{3} Attack, +{4} Defense");
        messageCallback.send(format.format(args));
    }

    protected int levelRequirement(){
        return LEVEL_REQUIREMENT * level;
    }

    protected int healthGain(){
        return HEALTH_GAIN * level;
    }

    protected int attackGain(){
        return ATTACK_GAIN * level;
    }

    protected int defenseGain(){
        return DEFENSE_GAIN * level;
    }

    @Override
    public void accept(Unit unit) {
        unit.visit(this);
    }

    public void visit(Player p){
        // Do nothing
    }

    /**
     * Fight the enemy.
     * @param e: the enemy that this player visits on the board.
     */
    public void visit(Enemy e){
        battle(e);
        if(!e.isAlive()){
            addExperience(e.experienceValue());
            notifySwap(this, e);
            swapPosition(e);
            e.onDeath();
        }
    }

    @Override
    public void onDeath() {
        this.tile = DEAD_PLAYER_TILE;

        // Send a death message using the message callback
        messageCallback.send("You lost.");
    }

    public void onGameTick(char operation, List<Enemy> enemies, Map<Position, Tile> tiles) {
        switch(operation) {
            case LEFT:
                interact(tiles.get(position.left()));
                break;
            case RIGHT:
                interact(tiles.get(position.right()));
                break;
            case UP:
                interact(tiles.get(position.up()));
                break;
            case DOWN:
                interact(tiles.get(position.down()));
                break;
            case SPECIAL_ABILITY:
                onAbilityCast(enemies);
                break;
            case STAND_STILL:
                break;
        }
    }

    public void onAbilityCast(List<Enemy> enemies) {
        try {
            //this.resource.cast();
            this.cast(enemies);
        }
        catch (Exception e) {
            this.messageCallback.send(e.getMessage());
        }
    }

    public abstract void cast(List<Enemy> enemies) throws Exception;

    public List<Enemy> getEnemiesInRange(List<Enemy> enemies, int range)
    {
        return enemies.stream()
                .filter(enemy -> this.position.range(enemy.getPosition()) < range)
                .collect(Collectors.toCollection(() -> new ArrayList<>(enemies.size())));
    }

    @Override
    public String description() {
        Object[] args = {level, experience, resource};
        MessageFormat format = new MessageFormat("Level: {0}\tExperience: {1}\t{2}\t");
        return super.description() + format.format(args);
    }

    @Override
    public String toString() {
        return isAlive() ? super.toString() : String.valueOf(DEAD_PLAYER_TILE);
    }
}
