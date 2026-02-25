package utils;

import model.tiles.Tile;

public interface SwapPublisher {
    public void notifySwap(Tile tile1, Tile tile2);
}
