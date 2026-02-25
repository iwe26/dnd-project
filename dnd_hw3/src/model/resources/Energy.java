package model.resources;

public class Energy extends Resource{
    public Energy(int max, int cost, int regenerationRate) {
        super(max, cost, regenerationRate);
        this.name = "Energy";
    }
}
