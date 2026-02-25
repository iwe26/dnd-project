package model.resources;

public abstract class Resource {
    protected int current;
    protected int max;
    protected int cost;
    protected int regenerationRate;
    protected String name;

    public Resource(int max, int cost, int regenerationRate) {
        this.current = max;
        this.max = max;
        this.cost = cost;
        this.regenerationRate = regenerationRate;
        this.name = "resource";
    }

    public Resource(int max, int cost, int regenerationRate, int current) {
        this.current = current;
        this.max = max;
        this.cost = cost;
        this.regenerationRate = regenerationRate;
        this.name = "resource";
    }

    public void load(int toLoad)
    {
        current = Math.min(current + toLoad, max);
    }

    public int getMax() {
        return max;
    }

    public void increaseMax(int addition) {
        this.max += addition;
    }

    public void setRegenerationRate(int regenerationRate) {
        this.regenerationRate = regenerationRate;
    }

    public void regenerate() {
        load(regenerationRate);
    }

    public void fill()
    {
        current = max;
    }

    public void cast() throws Exception {
        if (!canCast())
            throw new Exception("Can't cast, not enough " + name);

        current -= cost;
    }

    public boolean canCast()
    {
        return current - cost >= 0;
    }

    public int getCurrent() {
        return current;
    }

    @Override
    public String toString() {
        return name + ": " + getCurrent() + "/" + getMax();
    }
}
