package model.tiles.units.enemies;

import model.tiles.Tile;
import model.tiles.units.players.Player;
import utils.Position;

import java.util.List;
import java.util.Map;

public class Monster extends Enemy {
    private int visionRange;

    public Monster(char tile, String name, int hitPoints, int attack, int defense, int experienceValue, int visionRange) {
        super(tile, name, hitPoints, attack, defense, experienceValue);
        this.visionRange = visionRange;
    }

    @Override
    public void onGameTick(Player player, Map<Position, Tile> tiles) {
        Position newPos = null;
        if (this.position.range(player.getPosition()) < visionRange) {
            int dx = this.position.getX() - player.getPosition().getX();
            int dy = this.position.getY() - player.getPosition().getY();

            if (Math.abs(dx) > Math.abs(dy)) {
                if (dx > 0)
                    newPos = position.left();
                else
                    newPos = position.right();
            }
            else {
                if (dy > 0)
                    newPos = position.up();
                else
                    newPos = position.down();
            }
        }
        else {
            int randomStep = this.generator.generate(5);
            Position[] newPosOptions = new Position[] {
                    position.left(),
                    position.right(),
                    position.up(),
                    position.down(),
                    position};
            newPos = newPosOptions[randomStep];
        }
        this.interact(tiles.get(newPos));
    }
}
