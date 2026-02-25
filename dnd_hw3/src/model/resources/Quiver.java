package model.resources;

public class Quiver extends Resource {
    public Quiver(int regenerationRate, int current) {
        super(Integer.MAX_VALUE, 1, regenerationRate, current);
        name = "Arrows";
    }

    @Override
    public String toString() {
        return name + ": " + getCurrent();
    }
}
