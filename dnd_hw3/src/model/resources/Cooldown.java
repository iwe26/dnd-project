package model.resources;

public class Cooldown extends Resource{

    public Cooldown(int cost) {
        super(cost, cost, 1);
        this.name = "Cooldown";
    }

    @Override
    public int getCurrent() {
        return getMax() - current;
    }
}
