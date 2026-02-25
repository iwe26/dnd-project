package model.tiles.units.players;

import model.tiles.Tile;
import model.tiles.units.enemies.Enemy;
import utils.Position;
import model.resources.Mana;

import java.text.MessageFormat;
import java.util.List;
import java.util.Map;

public class Mage extends Player{
    private int spellPower;
    private int hitsCount;
    private int abilityRange;

    protected static final int MAX_MANA_GAIN = 25;
    protected static final double CURRENT_MANA_GAIN = 1.0 / 4;
    protected static final int SPELL_POWER_GAIN = 1;

    public Mage(String name, int hitPoints, int attack, int defense, int manaPool, int manaCost, int spellPower, int hitsCount, int abilityRange) {
        super(name, hitPoints, attack, defense);
        this.resource = new Mana(manaPool, manaCost, this.level, (int)(manaPool * CURRENT_MANA_GAIN));
        this.spellPower = spellPower;
        this.hitsCount = hitsCount;
        this.abilityRange = abilityRange;
    }

    @Override
    public void levelUp() {
        super.levelUp();
        int manaGain = maxManaGain();
        int spellPowerGain = spellPowerGain();
        this.resource.increaseMax(manaGain);
        this.resource.load(currentManaGain());
        this.resource.setRegenerationRate(this.level);
        this.spellPower += spellPowerGain;

        // send level up info
        Object[] args = {manaGain, spellPowerGain};
        MessageFormat format = new MessageFormat("\t\t+{0} maximum mana, +{1} spell power");
        messageCallback.send(format.format(args));
    }

    private int maxManaGain(){
        return MAX_MANA_GAIN * level;
    }

    private int currentManaGain(){
        return (int)(CURRENT_MANA_GAIN * resource.getMax());
    }

    private int spellPowerGain(){
        return SPELL_POWER_GAIN * level;
    }

    @Override
    public void onGameTick(char operation, List<Enemy> enemies, Map<Position, Tile> tiles) {
        resource.regenerate();
        super.onGameTick(operation, enemies, tiles);
    }

    @Override
    public void cast(List<Enemy> enemies) throws Exception {
        this.resource.cast();
        messageCallback.send(name + " cast Blizzard.");
        int hits = 0;
        List<Enemy> enemiesInRange = getEnemiesInRange(enemies, abilityRange);

        while (hits < this.hitsCount && !enemiesInRange.isEmpty()) {
            // attack one of the enemies in range
            int enemyIndexToHit = generator.generate(enemiesInRange.size() - 1);
            Enemy enemy = enemiesInRange.get(enemyIndexToHit);
            int damage = enemy.receiveDamage(spellPower);
            messageCallback.send(name + " hit " + enemy.getName() + " for " + damage + " ability damage.");

            // update the current list if the enemy dies from the attack, and add xp
            if (!enemy.isAlive()) {
                enemiesInRange.remove(enemyIndexToHit);
                addExperience(enemy.experienceValue());
            }

            hits++;
        }
    }

    @Override
    public String description() {
        Object[] args = {spellPower};
        MessageFormat format = new MessageFormat("Spell Power: {0}\t");
        return super.description() + format.format(args);
    }
}
