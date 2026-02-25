package model.tiles.units.players;

import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import utils.Position;
import model.resources.Quiver;

import java.text.MessageFormat;
import java.util.List;
import java.util.Map;

public class Hunter extends Player {
    private int range;
    private int ticksCount;

    protected static final int TICKS_TO_RELOAD = 10;
    protected static final int ARROWS_MULTIPLIER = 10;
    protected static final int ATTACK_GAIN = 2;
    protected static final int DEFENSE_GAIN = 1;

    public Hunter(String name, int hitPoints, int attack, int defense, int range) {
        super(name, hitPoints, attack, defense);
        this.resource = new Quiver(this.level, this.level * ARROWS_MULTIPLIER);
        this.range = range;
        this.ticksCount = 0;
    }

    public int getArrows() {
        return this.resource.getCurrent();
    }

    @Override
    protected int attackGain(){
        return super.attackGain() + ATTACK_GAIN * level;
    }

    @Override
    protected int defenseGain(){
        return super.defenseGain() + DEFENSE_GAIN * level;
    }

    private int arrowsGain(){
        return ARROWS_MULTIPLIER * level;
    }

    @Override
    public void levelUp() {
        super.levelUp();
        int arrowsGain = arrowsGain();
        this.resource.setRegenerationRate(level);
        this.resource.load(arrowsGain);
    }

    @Override
    public void onGameTick(char operation, List<Enemy> enemies, Map<Position, Tile> tiles) {
        if (ticksCount == TICKS_TO_RELOAD) {
            resource.regenerate();
            ticksCount = 0;
        }
        else
            ticksCount++;

        super.onGameTick(operation, enemies, tiles);
    }

    @Override
    public void cast(List<Enemy> enemies) throws Exception{
        // look for enemies in range
        List<Enemy> enemiesInRange = getEnemiesInRange(enemies, range);

        // if there are no enemies in range, can't attack
        if (enemiesInRange.isEmpty()) {
            messageCallback.send(name + " tried to shoot an arrow but there were no enemies in range.");
            return;
        }

        this.resource.cast();

        // attack closest enemy in range
        Enemy enemy = getClosetEnemy(enemiesInRange);
        messageCallback.send(name + " fired an arrow at " + enemy + ".");
        int damage = enemy.receiveDamage(attack);
        messageCallback.send(name + " hit " + enemy.getName() + " for " + damage + " ability damage.");

        // add experience on enemy's death
        if (!enemy.isAlive())
            addExperience(enemy.experienceValue());
    }

    @Override
    public String description() {
        Object[] args = {range};
        MessageFormat format = new MessageFormat("Range: {0}\t");
        return super.description() + format.format(args);
    }

    private Enemy getClosetEnemy(List<Enemy> enemies) {
        Enemy enemy = null;

        double minDistance = Double.MAX_VALUE;
        for (Enemy e : enemies) {
            double currDist = position.range(e.getPosition());
            if (currDist < minDistance) {
                minDistance = currDist;
                enemy = e;
            }
        }

        return enemy;
    }
}
