package model.tiles;

import model.tiles.units.Unit;
import utils.Position;
import utils.SwapPublisher;
import utils.SwapSubscriber;

public abstract class Tile implements SwapPublisher {
    protected char tile;
    protected Position position;
    protected SwapSubscriber swapSubscriber;

    public Tile(char tile){
        this.tile = tile;
    }

    public Tile initialize(Position p){
        this.position = p;
        return this;
    }

    public void swapSubscribe(SwapSubscriber subscriber) {
        this.swapSubscriber = subscriber;
    }

    public void swapPosition(Tile t) {
        Position temp = t.position;
        t.position = this.position;
        this.position = temp;
    }

    public abstract void accept(Unit unit);

    public Position getPosition() {
        return position;
    }

    @Override
    public void notifySwap(Tile tile1, Tile tile2)
    {
        swapSubscriber.updateSwap(tile1, tile2);
    }

    @Override
    public String toString() {
        return String.valueOf(tile);
    }
}
