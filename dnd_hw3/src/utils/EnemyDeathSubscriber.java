package utils;

import model.tiles.units.enemies.Enemy;

public interface EnemyDeathSubscriber {
    public void updateDeath(Enemy enemy);
}
