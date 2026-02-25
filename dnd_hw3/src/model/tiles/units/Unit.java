package model.tiles.units;

import model.tiles.Empty;
import model.tiles.Tile;
import model.tiles.Wall;
import model.tiles.units.enemies.Enemy;
import model.tiles.units.players.Player;
import utils.Health;
import utils.Position;
import utils.SwapPublisher;
import utils.SwapSubscriber;
import utils.callbacks.DeathCallback;
import utils.callbacks.MessageCallback;
import utils.generators.Generator;

import java.text.MessageFormat;

public abstract class Unit extends Tile {
    protected String name;
    protected Health health;
    protected int attack;
    protected int defense;

    protected Generator generator;
    protected DeathCallback deathCallback;
    protected MessageCallback messageCallback;

    public int getAttack() {
        return attack;
    }

    public Health getHealth() {
        return health;
    }

    public int getDefense() {
        return defense;
    }

    public Unit(char tile, String name, int hitPoints, int attack, int defense) {
        super(tile);
        this.name = name;
        this.health = new Health(hitPoints);
        this.attack = attack;
        this.defense = defense;
    }

    public Unit initialize(Position p, Generator generator, DeathCallback deathCallback, MessageCallback messageCallback){
        super.initialize(p);
        this.generator = generator;
        this.deathCallback = deathCallback;
        this.messageCallback = messageCallback;
        return this;
    }

    public int attack(){
        int att = generator.generate(attack);
        messageCallback.send(name + " rolled " + att + " attack points.");
        return att;
    }

    public int defend(){
        int def = generator.generate(defense);
        messageCallback.send(name + " rolled " + def + " defense points.");
        return def;
    }

    public boolean isAlive(){
        return health.getCurrent() > 0;
    }

    public void battle(Unit enemy) {
        // send combat info
        messageCallback.send(name + " engaged in combat with " + enemy.name + ".");
        messageCallback.send(this.description());
        messageCallback.send(enemy.description());

        int attack = this.attack();
        int damageTaken = enemy.receiveDamage(attack);
        messageCallback.send(name + " dealt " + damageTaken + " damage to " + enemy.name + ".");
    }

    public int receiveDamage(int damage) {
        int defense = this.defend();
        int damageTaken = this.health.takeDamage(damage - defense);

        if (!isAlive())
            onDeath();

        return damageTaken;
    }

    /***
     * Function will start interaction between this unit and another one.
     * Happens on movement on the board.
     * The response of both units will be determined on run time (visitor pattern).
     * Visitor: Unit. Visited: Tile (including Unit).
     * @param t: the tile this interacts with (will be on the same position on the board)
     */
    public void interact(Tile t){
        t.accept(this);
    }

    // visiting Wall and Empty units is the same in all subtypes of Unit
    public void visit(Empty e){
        notifySwap(this, e);
        swapPosition(e);
    }

    public void visit(Wall w){
        // Do nothing
    }

    public abstract void visit(Player p);
    public abstract void visit(Enemy e);

    public abstract void onDeath();

    public String getName() {
        return name;
    }

    public String description() {
        Object[] args = {getName(), health, attack, defense};
        MessageFormat format = new MessageFormat("{0}\tHealth: {1}\tAttack: {2}\tDefense: {3}\t");
        return format.format(args);
    }
}
