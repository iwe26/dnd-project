package model.tiles.units.enemies;

import model.tiles.Empty;
import model.tiles.Tile;
import model.tiles.units.players.Player;
import utils.Position;

import java.util.Map;

public class Trap extends Enemy {
    private int visibilityTime;
    private int invisibilityTime;
    private int ticksCount;
    private boolean isVisible;

    private static final int RANGE = 2;

    public Trap(char tile, String name, int hitPoints, int attack, int defense, int experienceValue, int visibilityTime, int invisibilityTime) {
        super(tile, name, hitPoints, attack, defense, experienceValue);
        this.visibilityTime = visibilityTime;
        this.invisibilityTime = invisibilityTime;
        this.ticksCount = 0;
        this.isVisible = true;
    }

    public boolean isVisible() {
        return isVisible;
    }

    @Override
    public void onGameTick(Player player, Map<Position, Tile> tiles) {
        isVisible = ticksCount < visibilityTime;
        if (ticksCount == visibilityTime + invisibilityTime)
            ticksCount = 0;
        else
            ticksCount++;

        if (this.position.range(player.getPosition()) < RANGE)
            battle(player);
    }

    @Override
    public String toString() {
        return isVisible ? super.toString() : String.valueOf(Empty.EMPTY_TILE);
    }
}
