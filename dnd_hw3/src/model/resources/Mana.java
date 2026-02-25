package model.resources;

public class Mana extends Resource{
    public Mana(int max, int cost, int regenerationRate, int current) {
        super(max, cost, regenerationRate, current);
        this.name = "Mana";
    }
}
