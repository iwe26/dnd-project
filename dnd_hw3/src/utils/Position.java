package utils;

public class Position implements Comparable<Position>  {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double range(Position other){
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void add(Position other) {
        this.x += other.x;
        this.y += other.y;
    }

    // generator for movement in 2d
    public Position left() {
        return new Position(x - 1,y);
    }

    public Position right() {
        return new Position(x + 1,y);
    }

    public Position down() {
        return new Position(x,y + 1);
    }

    public Position up() {
        return new Position(x,y - 1);
    }

    @Override
    public int compareTo(Position o) {
        int dx = this.x - o.x;
        int dy = this.y - o.y;

        if (dy != 0)
            return dy;
        else
            return dx;
    }
}
