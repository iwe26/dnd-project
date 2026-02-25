package model.tiles.units.players;

import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import utils.Position;
import model.resources.Energy;

import java.util.List;
import java.util.Map;

public class Rogue extends Player{
    private static final int MAX_ENERGY = 100;
    private static final int ENERGY_REGENERATION = 10;
    protected static final int ATTACK_GAIN = 3;
    protected static final int RANGE = 2;

    public Rogue(String name, int hitPoints, int attack, int defense, int abilityCost) {
        super(name, hitPoints, attack, defense);
        this.resource = new Energy(MAX_ENERGY, abilityCost, ENERGY_REGENERATION);
    }

    @Override
    protected int attackGain(){
        return super.attackGain() + ATTACK_GAIN * level;
    }

    @Override
    public void levelUp() {
        super.levelUp();
        this.resource.fill();
    }

    @Override
    public void onGameTick(char operation, List<Enemy> enemies, Map<Position, Tile> tiles) {
        resource.regenerate();
        super.onGameTick(operation, enemies, tiles);
    }

    @Override
    public void cast(List<Enemy> enemies) throws Exception {
        this.resource.cast();
        messageCallback.send(name + " Fan of Knives.");
        // look for enemies in range
        List<Enemy> enemiesInRange = getEnemiesInRange(enemies, RANGE);

        // attack the enemies in range
        for (Enemy enemy : enemiesInRange) {
            int damage = enemy.receiveDamage(attack);
            messageCallback.send(name + " hit " + enemy.getName() + " for " + damage + " ability damage.");

            // add experience on enemy's death
            if (!enemy.isAlive())
                addExperience(enemy.experienceValue());
        }
    }
}
