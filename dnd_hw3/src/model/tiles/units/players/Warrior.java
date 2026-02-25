package model.tiles.units.players;

import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import utils.Position;
import model.resources.Cooldown;

import java.util.List;
import java.util.Map;

public class Warrior extends Player {
    protected static final int HEALTH_GAIN = 5;
    protected static final int ATTACK_GAIN = 2;
    protected static final int DEFENSE_GAIN = 1;
    protected static final int HEAL_MULTIPLIER = 10;
    protected static final int RANGE = 3;
    protected static final double PERCENTAGE_HIT = 0.10;

    public Warrior(String name, int hitPoints, int attack, int defense, int abilityCooldown) {
        super(name, hitPoints, attack, defense);
        this.resource = new Cooldown(abilityCooldown);
    }

    @Override
    protected int healthGain(){
        return super.healthGain() + HEALTH_GAIN * level;
    }

    @Override
    protected int attackGain(){
        return super.attackGain() + ATTACK_GAIN * level;
    }

    @Override
    protected int defenseGain(){
        return super.defenseGain() + DEFENSE_GAIN * level;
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
        int heal = HEAL_MULTIPLIER * defense;
        messageCallback.send(name + " used Avenger's Shield, healing for " + heal + ".");
        this.health.heal(heal);

        // look for enemies in range
        List<Enemy> enemiesInRange = getEnemiesInRange(enemies, RANGE);

        // if there are no enemies in range, can't attack
        if (enemiesInRange.isEmpty())
            return;

        // attack one of the enemies in range
        int enemyIndexToHit = generator.generate(enemiesInRange.size() - 1);
        Enemy enemy = enemiesInRange.get(enemyIndexToHit);
        int damage = enemy.receiveDamage((int)(PERCENTAGE_HIT * this.health.getCapacity()));
        messageCallback.send(name + " hit " + enemy.getName() + " for " + damage + " ability damage.");

        // add experience on enemy's death
        if (!enemy.isAlive())
            addExperience(enemy.experienceValue());
    }


}
